const formulario = document.getElementById("formRegistro");
const titulo = document.getElementById("titulo");

const errorNombre = document.getElementById("errorNombre");
const errorApellido = document.getElementById("errorApellido");
const errorEdad = document.getElementById("errorEdad");
const errorEmail = document.getElementById("errorEmail");
const errorCarrera = document.getElementById("errorCarrera");

function estaVacio(texto) {
  return texto.trim() === "";
}

function mostrarError(elemento, mensaje) {
  elemento.innerText = mensaje;
}

function limpiarErrores() {
  errorNombre.innerText = "";
  errorApellido.innerText = "";
  errorEdad.innerText = "";
  errorEmail.innerText = "";
  errorCarrera.innerText = "";
}

function validarFormulario() {
  const nombre = formulario.nombre.value;
  const apellido = formulario.apellido.value;
  const edadTexto = formulario.edad.value;
  const edad = Number(edadTexto);
  const email = formulario.email.value;
  const carrera = formulario.carrera.value;

  let esValido = true;

  if (estaVacio(nombre)) {
    mostrarError(errorNombre, "Debe ingresar un nombre.");
    esValido = false;
  }

  if (estaVacio(apellido)) {
    mostrarError(errorApellido, "Debe ingresar un apellido.");
    esValido = false;
  }

  if (edadTexto === "") {
    mostrarError(errorEdad, "Debe ingresar una edad.");
    esValido = false;
  } else if (edad < 16 || edad > 100) {
    mostrarError(errorEdad, "La edad debe estar entre 16 y 100 años.");
    esValido = false;
  }

  if (estaVacio(email)) {
    mostrarError(errorEmail, "Debe ingresar un email.");
    esValido = false;
  } else if (!email.includes("@") || !email.includes(".")) {
    mostrarError(errorEmail, "Debe ingresar un email válido.");
    esValido = false;
  }

  if (carrera === "") {
    mostrarError(errorCarrera, "Debe seleccionar una carrera.");
    esValido = false;
  }

  return esValido;
}

function registrarAlumno(evento) {
  evento.preventDefault();

  limpiarErrores();

  if (!validarFormulario()) {
    return;
  }

  titulo.innerText = "Alumno registrado correctamente";
}

// formulario.addEventListener("submit", registrarAlumno);
