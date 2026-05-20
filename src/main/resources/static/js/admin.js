document.addEventListener("DOMContentLoaded", function(){
    cargarRoles();
    cargarUsuarios();
    cargarRolesSelect();
    usuarioLogueado();
});

function cargarRoles(){

    const tabla = document.getElementById("tablaRoles");
    if(!tabla) return;

    fetch("/admin/roles")
        .then(response => response.json())
        .then(data => {

            tabla.innerHTML = "";

            data.forEach(rol => {

                const fila = `
                    <tr>
                        <td>${rol.id}</td>
                        <td>${rol.nombreRol}</td>
                    </tr>
                `;

                tabla.innerHTML += fila;

            });

        });
}

function cargarUsuarios(){

    const tabla = document.getElementById("tablaUsuarios");
    if(!tabla) return;

    fetch("/admin/usuarios")
        .then(response => response.json())
        .then(data => {

            tabla.innerHTML = "";

            data.forEach(usuario => {

                const fila = `
                    <tr>
                        <td>${usuario.id}</td>
                        <td>${usuario.nombre}</td>
                        <td>${usuario.apellido}</td>
                        <td>${usuario.apellido2}</td>
                        <td>${usuario.dni}</td>
                        <td>${usuario.telefono}</td>
                        <td>${usuario.rol}</td>
                        <td>${usuario.usuario}</td>
                        <td>${usuario.password}</td>
                    </tr>
                `;

                tabla.innerHTML += fila;

            });

        });
}

function cargarRolesSelect(){

    const select = document.getElementById("selectRol");

    if(!select) return;

    fetch("/admin/roles")
    .then(response => response.json())
    .then(data => {

        data.forEach(rol => {

            const option = document.createElement("option");

            option.value = rol.id;
            option.textContent = rol.nombreRol;

            select.appendChild(option);

        });
        console.log("Cargando roles...");
    });
}

function usuarioLogueado(){
fetch("/usuario-logueado")
    .then(response => response.json())
    .then(data => {

        document.getElementById("nombreUsuario").textContent = data.nombre + " " + data.apellido;
    });
}