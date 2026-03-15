/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

var vista, modal;
$(document).ready(function () {
    $('#btnBuscar').on('click', modal);
    $('#libromayor').on('click', mayor);
    $('#primeraim').on('click', '#example1 tbody > tr > td a[id=idcuenta]', Dato);
    entrada();
});

function entrada() {

    $('#cuenta').val("");
}

function Dato(e) {
    modal = e.currentTarget;
    var actual = $(modal).parent().parent();
    var codigo = $(actual).find('> td[id="codigo"]').text();
    var nombre = $(actual).find('> td[id="nombre"]').text();
    if (((codigo !== '' && nombre !== '') || (typeof codigo !== 'undefined' && typeof nombre !== 'undifined'))) {
        seteardatos(nombre, codigo);
    }

}
function seteardatos(nombre, codigo) {
    $('#cuenta').text(codigo);
    $('#codig').val(codigo);
    $('#nombre').text(nombre);
    $('#modalcuenta').modal('hide');


    if (window.XMLHttpRequest) {
        xmlhttp = new XMLHttpRequest();
    } else {
        xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
    }

    xmlhttp.onreadystatechange = function () {
        if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
            document.getElementById("mayor").innerHTML = xmlhttp.responseText;
            cargarpaginacion();
        }
    }
    xmlhttp.open("GET", "tblmayorcuenta.jsp?codigo=" + codigo, true);
    xmlhttp.send();

}
function modal(e) {
    $('#modalcuenta').modal('show');
    var vvista = e.currentTarget;

}

//DESPLEGAR LA MODAL
function ID(id) {
    var v = $(id).val();
    lista(v);


}
function mayor(e) {
    var inicio = $('#inicio').val();
    var fin = $('#fin').val();

    var data;
    if (inicio === "" || fin === "" || typeof inicio === 'undefined' || typeof fin === 'undefined') {
        swal("¡Error!", "Campos Invalidos", "error");
    } else {
        data = {
            'inicio': inicio,
            'fin': fin
        };

        $.ajax({
            url: "ServletNiveles",
            type: "POST",
            data: data,
            success: function (data) {
                var json = JSON.parse(data);
                var mensaje = json.mensaje;
                var primero = json.primero;
                if (primero === "INCORRECTO") {// VALIDAR LOS NIVELES
                    swal("¡Error!", mensaje, "error");
                }else if(primero === "CORRECTO"){// MOSTRAR LOS REGISTROS
                    tabla(inicio,fin);
                }

            }
        });
    }


}

function tabla(inicio,fin) {
    var array=new Array();
    array.push(inicio);
    array.push(fin);
    if (window.XMLHttpRequest) {
        xmlhttp = new XMLHttpRequest();
    } else {
        xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
    }

    xmlhttp.onreadystatechange = function () {
        if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
            document.getElementById("libro").innerHTML = xmlhttp.responseText;
            cargarpaginacion2();
        }
    }
    xmlhttp.open("GET", "TablaLibroMayor.jsp?inicio=" +(inicio+""+fin), true);
    xmlhttp.send();
}
function lista(id) {
    if (window.XMLHttpRequest) {
        xmlhttp = new XMLHttpRequest();
    } else {
        xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
    }

    xmlhttp.onreadystatechange = function () {
        if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
            document.getElementById("primeraim").innerHTML = xmlhttp.responseText;
            cargarpaginacion();
        }
    }
    xmlhttp.open("GET", "tblcatalogo.jsp?id=" + id, true);
    xmlhttp.send();
}

function cargarpaginacion() {
    $('#example1').DataTable()
    $('#example2').DataTable({
        'lengthChange': false,
        'ordering': true,
        'info': true,
        'autoWidth': false
    });
}

function cargarpaginacion2() {
    $('#example1').DataTable()
    $('#example2').DataTable({
        'lengthChange': false,
        'ordering': false,
        'info': false,
        'autoWidth': false
    });
}
