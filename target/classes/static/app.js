let registro = false;

function modoLogin() {
registro = false;
document.getElementById("campoNombre").classList.add("d-none");
document.getElementById("btnAccion").textContent = "Ingresar";
document.getElementById("btnAccion").setAttribute("onclick", "login()");
document.getElementById("tabLogin").classList.add("active");
document.getElementById("tabRegistro").classList.remove("active");
}

function modoRegistro() {
registro = true;
document.getElementById("campoNombre").classList.remove("d-none");
document.getElementById("btnAccion").textContent = "Crear cuenta";
document.getElementById("btnAccion").setAttribute("onclick", "registrar()");
document.getElementById("tabRegistro").classList.add("active");
document.getElementById("tabLogin").classList.remove("active");
}

async function login() {
const username = document.getElementById("username").value.trim();
const password = document.getElementById("password").value.trim();
const mensaje = document.getElementById("mensaje");
mensaje.textContent = "";

const res = await fetch("/api/auth/login", {
method: "POST",
headers: {"Content-Type": "application/json"},
body: JSON.stringify({username, password})
});

if (!res.ok) {
mensaje.textContent = "Usuario o contraseña incorrectos";
return;
}

const data = await res.json();
localStorage.setItem("token", data.token);
localStorage.setItem("rol", data.rol);
localStorage.setItem("nombre", data.nombre);
window.location.href = "/dashboard.html";
}

async function registrar() {
const nombre = document.getElementById("nombre").value.trim();
const username = document.getElementById("username").value.trim();
const password = document.getElementById("password").value.trim();

const res = await fetch("/api/auth/register", {
method: "POST",
headers: {"Content-Type": "application/json"},
body: JSON.stringify({nombre, username, password})
});

if (!res.ok) {
document.getElementById("mensaje").textContent = "No se pudo registrar";
return;
}

const data = await res.json();
localStorage.setItem("token", data.token);
localStorage.setItem("rol", data.rol);
localStorage.setItem("nombre", data.nombre);
window.location.href = "/dashboard.html";
}
