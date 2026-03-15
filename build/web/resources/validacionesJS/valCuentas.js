/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/* global m, cuenta */

var tr;
var padreCuenta;
$(document).ready(function () {
    $('#primeraim').on('click', '#example1 tbody > tr > td a[id=idcuenta]', recuperarD);
    $('#registrar').on('click', registrarDatos);
    $('#registrar').attr("disabled", true);
    limpiar();
});
function limpiar() {
    $('#codigo').val('');
    $('#descripcion').val('');
    $("#cuentaR").prop("checked", false);

}


function registrarDatos() {
    var codigo = $('#codigo').val();
    var descripcion = $('#descripcion').val();
    var cuentar = $("#cuentaR:checked").val();

    var data;
    var rcuenta;


    if (descripcion !== "" && codigo !== "") {


        if (typeof cuentar === 'undefined') {
            rcuenta = "f";
            data = {
                'codcuenta': codigo,
                'descuenta': descripcion,
                'rcuenta': rcuenta,
                'segundo': "si",
                'padre': cuentaPadre
            };
        } else {
            rcuenta = "t";
            data = {
                'codcuenta': codigo,
                'descuenta': descripcion,
                'rcuenta': rcuenta,
                'segundo': "si",
                'padre': cuentaPadre
            };
        }

        $.ajax({
            url: "ServletCuenta",
            type: "POST",
            data: data,
            success: function (data) {

            }
        });
        
        limpiar();

    } else {
        swal("¡Error!",
                "Llenar Campos",
                "error");
    }


}

function nivel(codigo) {
    $("#cuentaR").prop("checked", false);
    var data = {
        'codigo': codigo,
        'primero': "si"
    };
    $.ajax({
        url: "ServletCuenta",
        type: "post",
        data: data,
        success: function (data) {
            var json = JSON.parse(data);
            var cuentaC = json.codigoC;

            $('#codigo').val(cuentaC);

            var nivel = json.nivel;
            var rcuenta = json.cuenta;


            var div = document.getElementById("div-toogle");

            if (nivel >= 2 && rcuenta === "f") {
                if (div.getAttribute("hidden") === "") {
                    div.removeAttribute("hidden");
                }
            } else {
                div.setAttribute("hidden", "");
            }
        }

    });
}

function recuperarD(e) {
    limpiar();
    tr = e.currentTarget;
    var actual = $(tr).parent().parent();
    var codigo = $(actual).find('> td[id="codigo"]').text();
    var nombre = $(actual).find('> td[id="nombre"]').text();
    if (((codigo !== '' && nombre !== '') || (typeof codigo !== 'undefined' && typeof nombre !== 'undifined'))) {
        $('#registrar').attr("disabled", false);
        nivel(codigo);
        cuentaPadre = codigo;
    }


}


function obtenervalor(id) {

    $("#cuentaR").prop("checked", false);
    $('#registrar').attr("disabled", false);
    var v = $(id).val();
    if (v > 0) {
        nivel(v);
        cuentaPadre = v;

    } else {
        $('#codigo').val("");
    }
    lista(v);


}


function valor(id) {
    
    var v = $(id).val();
    console.log(v);
    if (window.XMLHttpRequest) {
        xmlhttp = new XMLHttpRequest();
    } else {
        xmlhttp = new ActiveXObject("Microsoft.XMLHTTP");
    }

    xmlhttp.onreadystatechange = function () {
        if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
            document.getElementById("catalogo").innerHTML = xmlhttp.responseText;
            cargarpaginacion();
        }
    }
    xmlhttp.open("GET", "CatalogoC.jsp?id=" + v, true);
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
    $('#example1').DataTable();
    $('#example2').DataTable({
        'paging': true,
        'lengthChange': false,
        'searching': false,
        'ordering': true,
        'info': true,
        'autoWidth': false
    });
}

