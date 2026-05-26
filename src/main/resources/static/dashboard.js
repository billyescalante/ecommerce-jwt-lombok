const token = localStorage.getItem("token");
const rol = localStorage.getItem("rol");
const nombre = localStorage.getItem("nombre");
let productos = [];
let categorias = [];
let vendedores = [];
let pedidos = [];

if (!token) window.location.href = "/";

function h() {
return {"Authorization": "Bearer " + token};
}

function img(url) {
return url || "https://placehold.co/400x300?text=Producto";
}

function money(v) {
return Number(v || 0).toFixed(2);
}

async function iniciar() {
document.getElementById("usuarioInfo").textContent = `${nombre} - ${nombreRol(rol)}`;
configurarRol();
await cargarCategorias();
await cargarProductos();
if (rol === "ROLE_ADMIN") await cargarVendedores();
if (rol === "ROLE_CLIENTE") {
await cargarCarrito();
mostrar("tienda");
} else {
mostrar("productos");
}
await cargarPedidos();
}

function nombreRol(r) {
if (r === "ROLE_ADMIN") return "Administrador";
if (r === "ROLE_VENDEDOR") return "Vendedor";
return "Cliente";
}

function configurarRol() {
document.querySelectorAll(".admin-only").forEach(e => e.style.display = rol === "ROLE_ADMIN" ? "" : "none");
document.querySelectorAll(".cliente-only").forEach(e => e.style.display = rol === "ROLE_CLIENTE" ? "" : "none");
document.querySelectorAll(".admin-vendedor").forEach(e => e.style.display = (rol === "ROLE_ADMIN" || rol === "ROLE_VENDEDOR") ? "" : "none");
}

function mostrar(id) {
document.querySelectorAll(".seccion").forEach(s => s.classList.add("d-none"));
document.getElementById(id).classList.remove("d-none");
if (id === "pedidos") cargarPedidos();
if (id === "carrito") cargarCarrito();
}

async function cargarCategorias() {
const res = await fetch("/api/categorias", {headers: h()});
categorias = await res.json();

document.getElementById("productoCategoria").innerHTML = categorias.map(c => `<option value="${c.id}">${c.nombre}</option>`).join("");

const tbody = document.getElementById("tablaCategorias");
if (tbody) {
tbody.innerHTML = "";
categorias.forEach(c => {
tbody.innerHTML += `
<tr>
<td>${c.nombre}</td>
<td>${c.descripcion || ""}</td>
<td>
<button class="btn btn-warning btn-sm" onclick="editarCategoria(${c.id})">Editar</button>
<button class="btn btn-danger btn-sm" onclick="eliminarCategoria(${c.id})">Eliminar</button>
</td>
</tr>`;
});
}
}

async function guardarCategoria() {
const id = document.getElementById("categoriaId").value;
const form = new FormData();
form.append("nombre", document.getElementById("categoriaNombre").value);
form.append("descripcion", document.getElementById("categoriaDescripcion").value);

const res = await fetch(id ? "/api/categorias/" + id : "/api/categorias", {
method: id ? "PUT" : "POST",
headers: h(),
body: form
});

if (res.ok) {
document.getElementById("categoriaId").value = "";
document.getElementById("categoriaNombre").value = "";
document.getElementById("categoriaDescripcion").value = "";
await cargarCategorias();
}
}

function editarCategoria(id) {
const c = categorias.find(x => x.id === id);
document.getElementById("categoriaId").value = c.id;
document.getElementById("categoriaNombre").value = c.nombre;
document.getElementById("categoriaDescripcion").value = c.descripcion || "";
}

async function eliminarCategoria(id) {
if (!confirm("¿Eliminar categoría?")) return;
const res = await fetch("/api/categorias/" + id, {method: "DELETE", headers: h()});
if (res.ok) await cargarCategorias();
}

async function cargarVendedores() {
const res = await fetch("/api/usuarios/vendedores", {headers: h()});
vendedores = await res.json();
document.getElementById("productoVendedor").innerHTML = vendedores.map(v => `<option value="${v.id}">${v.nombre}</option>`).join("");
}

async function cargarProductos() {
const endpoint = rol === "ROLE_VENDEDOR" ? "/api/productos/mis-productos" : "/api/productos";
const res = await fetch(endpoint, {headers: h()});
productos = await res.json();

const tbody = document.getElementById("tablaProductos");
tbody.innerHTML = "";

productos.forEach(p => {
tbody.innerHTML += `
<tr>
<td><img class="product-img" src="${img(p.imagenUrl)}"></td>
<td>${p.nombre}</td>
<td>${p.categoriaNombre}</td>
<td>S/ ${money(p.precio)}</td>
<td>${p.stock}</td>
<td>${p.vendedorNombre || ""}</td>
<td>
<button class="btn btn-warning btn-sm" onclick="editarProducto(${p.id})">Editar</button>
<button class="btn btn-danger btn-sm" onclick="eliminarProducto(${p.id})">Eliminar</button>
</td>
</tr>`;
});

cargarTienda();
}

function cargarTienda() {
const cont = document.getElementById("listaTienda");
if (!cont) return;

cont.innerHTML = "";
productos.forEach(p => {
cont.innerHTML += `
<div class="col-md-4">
<div class="card product-card">
<img src="${img(p.imagenUrl)}" class="store-img">
<div class="card-body">
<span class="badge text-bg-primary mb-2">${p.categoriaNombre}</span>
<h5>${p.nombre}</h5>
<p class="text-muted">${p.descripcion || ""}</p>
<h4>S/ ${money(p.precio)}</h4>
<p>Stock: ${p.stock}</p>
<div class="d-flex gap-2">
<input id="cant-${p.id}" type="number" value="1" min="1" max="${p.stock}" class="form-control">
<button class="btn btn-success" onclick="agregarCarrito(${p.id})">Agregar</button>
</div>
</div>
</div>
</div>`;
});
}

async function guardarProducto() {
const id = document.getElementById("productoId").value;
const form = new FormData();
form.append("nombre", document.getElementById("productoNombre").value);
form.append("descripcion", document.getElementById("productoDescripcion").value);
form.append("precio", document.getElementById("productoPrecio").value);
form.append("stock", document.getElementById("productoStock").value);
form.append("categoriaId", document.getElementById("productoCategoria").value);

if (rol === "ROLE_ADMIN") {
form.append("vendedorId", document.getElementById("productoVendedor").value);
}

const imagen = document.getElementById("productoImagen").files[0];
if (imagen) form.append("imagen", imagen);

const res = await fetch(id ? "/api/productos/" + id : "/api/productos", {
method: id ? "PUT" : "POST",
headers: h(),
body: form
});

if (res.ok) {
limpiarProducto();
await cargarProductos();
} else {
alert("No se pudo guardar producto");
}
}

function editarProducto(id) {
const p = productos.find(x => x.id === id);
document.getElementById("productoId").value = p.id;
document.getElementById("productoNombre").value = p.nombre;
document.getElementById("productoDescripcion").value = p.descripcion || "";
document.getElementById("productoPrecio").value = p.precio;
document.getElementById("productoStock").value = p.stock;
document.getElementById("productoCategoria").value = p.categoriaId;
}

async function eliminarProducto(id) {
if (!confirm("¿Eliminar producto?")) return;
const res = await fetch("/api/productos/" + id, {method: "DELETE", headers: h()});
if (res.ok) await cargarProductos();
}

function limpiarProducto() {
["productoId","productoNombre","productoDescripcion","productoPrecio","productoStock"].forEach(id => document.getElementById(id).value = "");
document.getElementById("productoImagen").value = "";
}

async function agregarCarrito(productoId) {
const cantidad = document.getElementById("cant-" + productoId).value;
const form = new FormData();
form.append("productoId", productoId);
form.append("cantidad", cantidad);

const res = await fetch("/api/carrito", {method: "POST", headers: h(), body: form});
if (res.ok) {
alert("Producto agregado al carrito");
await cargarCarrito();
} else {
alert("No se pudo agregar. Revisa el stock.");
}
}

async function cargarCarrito() {
if (rol !== "ROLE_CLIENTE") return;

const res = await fetch("/api/carrito/resumen", {headers: h()});
const data = await res.json();

document.getElementById("totalCarrito").textContent = money(data.total);

const tbody = document.getElementById("tablaCarrito");
tbody.innerHTML = "";

data.items.forEach(i => {
tbody.innerHTML += `
<tr>
<td>${i.productoNombre}</td>
<td>S/ ${money(i.precio)}</td>
<td><input class="form-control" type="number" value="${i.cantidad}" min="1" onchange="cambiarCantidad(${i.id}, this.value)"></td>
<td>S/ ${money(i.subtotal)}</td>
<td><button class="btn btn-danger btn-sm" onclick="eliminarCarrito(${i.id})">Eliminar</button></td>
</tr>`;
});
}

async function cambiarCantidad(id, cantidad) {
const form = new FormData();
form.append("cantidad", cantidad);
const res = await fetch("/api/carrito/" + id, {method: "PUT", headers: h(), body: form});
if (res.ok) await cargarCarrito();
}

async function eliminarCarrito(id) {
const res = await fetch("/api/carrito/" + id, {method: "DELETE", headers: h()});
if (res.ok) await cargarCarrito();
}

async function generarPedido() {
const res = await fetch("/api/pedidos", {method: "POST", headers: h()});
if (res.ok) {
alert("Pedido generado correctamente");
await cargarCarrito();
await cargarProductos();
await cargarPedidos();
mostrar("pedidos");
} else {
alert("No se pudo generar el pedido");
}
}

async function cargarPedidos() {
const endpoint = rol === "ROLE_CLIENTE" ? "/api/pedidos/mis-pedidos" : "/api/pedidos";
const res = await fetch(endpoint, {headers: h()});
pedidos = await res.json();

const cont = document.getElementById("listaPedidos");
cont.innerHTML = "";

pedidos.forEach(p => {
const detalles = p.detalles.map(d => `<li>${d.productoNombre} x ${d.cantidad} - S/ ${money(d.subtotal)}</li>`).join("");

cont.innerHTML += `
<div class="border rounded-4 p-3 mb-3 bg-light">
<div class="d-flex justify-content-between flex-wrap">
<div>
<h5>Pedido #${p.id}</h5>
<p class="mb-1">Cliente: ${p.clienteNombre}</p>
<p class="mb-1">Estado: <b>${p.estado}</b></p>
<p class="mb-1">Total: <b>S/ ${money(p.total)}</b></p>
</div>
${rol !== "ROLE_CLIENTE" ? `
<div>
<select class="form-select mb-2" id="estado-${p.id}">
<option ${p.estado === "PENDIENTE" ? "selected" : ""}>PENDIENTE</option>
<option ${p.estado === "PAGADO" ? "selected" : ""}>PAGADO</option>
<option ${p.estado === "ENVIADO" ? "selected" : ""}>ENVIADO</option>
<option ${p.estado === "CANCELADO" ? "selected" : ""}>CANCELADO</option>
</select>
<button class="btn btn-primary btn-sm" onclick="cambiarEstado(${p.id})">Actualizar</button>
</div>` : ""}
</div>
<ul>${detalles}</ul>
</div>`;
});
}

async function cambiarEstado(id) {
const form = new FormData();
form.append("estado", document.getElementById("estado-" + id).value);
const res = await fetch("/api/pedidos/" + id + "/estado", {method: "PUT", headers: h(), body: form});
if (res.ok) await cargarPedidos();
}

function cerrarSesion() {
localStorage.clear();
window.location.href = "/";
}

iniciar();
