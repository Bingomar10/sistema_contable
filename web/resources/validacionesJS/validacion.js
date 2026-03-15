
/* global id, sumaA, double, parseFloat, sumaB, transaccionV, nombre, n, a, option, setearnombre */

var vista, modal;
var boolean;
var boleanInputValidacion;
$(document).ready(function () {
    $('#btnagregar').on('click', crear);
    $('#registro').on('click', transaccionV);
    $('#primeraim').on('click', '#example1 tbody > tr > td a[id=idcuenta]', recupera);
    $('#example').on('click', 'tbody > tr > td button[id=agregar]', modal);
    $('#example').on('click', 'tbody > tr > td button[id=eliminar]', eliminarcargoabono);

    // $('#example').on('focus', 'tbody > tr > td input[id=cargo]', validacionInput);
    //$('#example').on('focus', 'tbody > tr > td input[id=abono]', validacionInput);
    open2();
});
function open2() {

    $('#registro').attr("disabled", true);
    crear();
    crear();
    debehaber();
    boolean = false;
}

function transaccionV(e) {
    var codigos, cargos, abonos, referencia, numeroP, fecha;
    codigos = $('#example').find('tbody tr > td input[id=codigos]');
    cargos = $('#example').find('tbody tr > td input[id=cargo]');
    abonos = $('#example').find('tbody tr > td input[id=abono]');

    referencia = $('#referencia').val();
    fecha = $('#fecha').val();
    numeroP = $('#partida').val();

    var cod = new Array();
    var car = new Array();
    var abo = new Array();

    for (var i = 0; i < codigos.length; i++) {
        if ($(codigos[i]).val() !== "") {
            cod.push($(codigos[i]).val());
            car.push($(cargos[i]).val());
            abo.push($(abonos[i]).val());
        }
    }
    console.log(cod);
    var data = {
        'codigo[]': cod,
        'cargo[]': car,
        'abono[]': abo,
        'referencia': referencia,
        'fecha': fecha,
        'numeroPartida': numeroP,
        'tipo': "guardar"
    };

    if (referencia !== "") {
        $.ajax({
            url: "ServletTransaccion",
            type: "post",
            data: data,
            success: function (data) {
                var json = JSON.parse(data);
                var validacion = json.dato;
                var cuenta = json.cuenta;
                var mensaje = json.mensaje;
                var envio = json.envio;
                if (validacion === "INCORRECTO") {// FECHA INCORRECTA
                    swal("¡Error!", "Fecha no se encuentra entre los rangos", "error");
                } else if (envio === "1") {
                    swal("¡Error!", mensaje + ":" + cuenta, "error");
                } else if (envio === "2") {

                    swal("¡Exito!", "" + mensaje, "success");


                    window.location = "mostrarTransaccion.do";
                }
            }
        });
    } else {

        swal("¡Error!",
                "Debe Colocar referencia sobre la Partida",
                "error");
    }

}
function exito(cuenta) {
    swal("¡Exito!",
            "Entro" + cuenta,
            "success");


    return;
}
function error(cuenta) {
    swal("¡Error!",
            "Debe Solamente Cargar o Abonar :" + cuenta,
            "error");
}

function eliminarcargoabono(e) {
    var sel = e.currentTarget;
    var padre = $(sel).parent().parent().parent();
    var cantidad = $(padre).find('> tr > td button[id=eliminar]');
    for (var i = 0; i < cantidad.length; i++) {
        if (cantidad.length > 2) {
            if ($(cantidad[i]).is(sel)) {
                var selecc = $(cantidad[i]).parent().parent();
                $(selecc).remove();
            }
        } else {
            swal("¡Error!",
                    "Debe de Existir minimo 2 cuentas , una cargada y otra abonada.",
                    "error");


            return;
        }

    }

    debehaber();
}
function modal(e) {
    $('#modalcuenta').modal('show');
    var vvista = e.currentTarget;
    var actual = $(vvista).parent().parent().parent();
    var cant = $(actual).find('> tr > td button[id=agregar]');
    for (var i = 0; i < cant.length; i++) {
        if ($(cant[i]).is(vvista)) {
            vista = $(cant[i]);
        }
    }
}

function recupera(e) {
    modal = e.currentTarget;
    var actual = $(modal).parent().parent();
    var codigo = $(actual).find('> td[id="codigo"]').text();
    var nombre = $(actual).find('> td[id="nombre"]').text();
    if (((codigo !== '' && nombre !== '') || (typeof codigo !== 'undefined' && typeof nombre !== 'undifined')) && vista.length > 0) {
        seteardatos(vista, nombre, codigo);
    }
}

function seteardatos(tabla, nombre, codigo) {
    var padreTr = $(tabla).parent().parent();
    var setearnombre = $(padreTr).find('> td input[id="nombres"]');
    var setearcodigo = $(padreTr).find('> td input[id="codigos"]');
    var trueCargo = $(padreTr).find('> td input[id="cargo"]');
    var trueAbono = $(padreTr).find('> td input[id="abono"]');

    trueCargo.removeAttr("readonly");
    trueAbono.removeAttr("readonly");
    trueCargo.attr("onkeypress", "return event.charCode >= 48 && event.charCode <= 57  || event.charCode == 46 ");
    trueAbono.attr("onkeypress", "return event.charCode >= 48 && event.charCode <= 57  || event.charCode == 46 ");




    $(setearnombre).val(nombre);
    $(setearcodigo).val(codigo);
    $('#modalcuenta').modal('hide');
}

function crear(e) {
    var tbody = document.getElementById("tbody");
    var td1 = document.createElement("td");
    td1.setAttribute("name", "td1");
    var td2 = document.createElement("td");
    var td3 = document.createElement("td");
    var td4 = document.createElement("td");
    var td5 = document.createElement("td");
    var tr = document.createElement("tr");

    var div1 = document.createElement("div");
    div1.setAttribute("id", "id1");
    div1.setAttribute("name", "div1");

    var div2 = document.createElement("div");
    div2.setAttribute("id", "id2");
    div2.setAttribute("name", "div2");

    var input1 = document.createElement("INPUT");
    input1.setAttribute("id", "codigos");
    input1.setAttribute("name", "codigos");
    input1.setAttribute("type", "text");
    input1.setAttribute("class", "form-control");
    input1.setAttribute("readonly", "readonly");


    var input2 = document.createElement("INPUT");
    input2.setAttribute("id", "nombres");
    input2.setAttribute("name", "nombres");
    input2.setAttribute("type", "text");
    input2.setAttribute("class", "form-control");
    input2.setAttribute("readonly", "readonly");

    var input3 = document.createElement("INPUT");
    input3.setAttribute("id", "cargo");
    input3.setAttribute("name", "cargo");
    input3.setAttribute("type", "text");
    input3.setAttribute("onkeypress", "return event.charCode >= 48 && event.charCode <= 57  || event.charCode == 46 ");
    input3.setAttribute("onkeypress", "debehaber(this)");
    input3.setAttribute("class", "form-control");
    input3.setAttribute("placeholder", "$ 0.00");
    input3.setAttribute("min", "1");
    input3.setAttribute("onkeyup", "debehaber(this)");
    input3.setAttribute("readonly", "readonly");



    var input4 = document.createElement("INPUT");
    input4.setAttribute("id", "abono");
    input4.setAttribute("name", "abono");
    input4.setAttribute("type", "text");
    input4.setAttribute("onkeypress", "return event.charCode >= 48 && event.charCode <= 57  || event.charCode == 46");
    input4.setAttribute("onkeypress", "debehaber(this)");

    input4.setAttribute("class", "form-control");
    input4.setAttribute("placeholder", "$ 0.00");
    input4.setAttribute("min", "1");
    input4.setAttribute("onkeyup", "debehaber(this)");
    input4.setAttribute("readonly", "readonly");

    var input5 = document.createElement("button");
    input5.setAttribute("name", "eliminar");
    input5.setAttribute("id", "eliminar");

    input5.setAttribute("type", "button");
    input5.setAttribute("class", "btn btn-danger fa fa-trash");

    var input6 = document.createElement("button");
    input6.setAttribute("name", "agregar");
    input6.setAttribute("id", "agregar");
    input6.setAttribute("type", "button");
    input6.setAttribute("class", "btn btn-success fa fa-check");


    //agregar los imput a los div

    div1.appendChild(input3);
    div2.appendChild(input4);



    //input
    td2.appendChild(input1);
    td3.appendChild(input2);
    td4.appendChild(div1);
    td5.appendChild(div2);

    //botones
    td1.appendChild(input5);
    td1.appendChild(input6);


    tr.appendChild(td1);
    tr.appendChild(td2);
    tr.appendChild(td3);
    tr.appendChild(td4);

    tr.appendChild(td5);
    tr.appendChild(td5);
    tbody.appendChild(tr);

}
function debehaber(e) {
    var enviar = e.currentTarget;
    var cargo = $('#example').find('tbody tr > td input[id=cargo]');
    var codigo = $('#example').find('tbody tr > td input[id=codigos]');
    var sumaC = 0;

    for (var i = 0; i < cargo.length; i++) {
        if ($(codigo[i]).val() !== "") {
            if ($(cargo[i]).val() !== "" && parseFloat($(cargo[i]).val()) > 0) {
                var a = parseFloat($(cargo[i]).val()).toFixed(2);
                sumaC += parseFloat(a);
            }
        }
    }
    $('#tcargo').val(sumaC.toFixed(2));
    var abono;
    var sumaA = 0;
    abono = $('#example').find('tbody tr > td input[id=abono]');
    for (var c = 0; c < abono.length; c++) {
        if ($(codigo[c]).val() !== "") {
            if ($(abono[c]).val() !== "" && parseFloat($(abono[c]).val()) > 0) {
                var b = parseFloat($(abono[c]).val()).toFixed(2);
                sumaA += parseFloat(b);
            }
        }
    }
    $('#tabono').val(sumaA.toFixed(2));

    //Validacion de los imput con un solo cargo  o abono
    boleanInputValidacion = false;
    for (var x = 0; x < codigo.length; x++) {
        if ($(cargo[x]).val() !== "" || $(abono[x]).val() !== "") {
            if ($(cargo[x]).val() !== "" && $(abono[x]).val() !== "") {// ambos llenos marcar en rojo
                $(cargo[x]).attr("class", "form-control is-invalid");
                $(abono[x]).attr("class", "form-control is-invalid");
                boleanInputValidacion = false;// que no habilite el boton registra
            } else if ($(cargo[x]).val() !== "" && $(cargo[x]).val() > 0 && $(abono[x]).val() === "") {
                $(cargo[x]).attr("class", "form-control is-valid");
                $(abono[x]).attr("class", "form-control");
                boleanInputValidacion = true;
            } else if ($(cargo[x]).val() === "" && $(abono[x]).val() > 0 && $(abono[x]).val() !== "") {
                $(cargo[x]).attr("class", "form-control");
                $(abono[x]).attr("class", "form-control is-valid");
                boleanInputValidacion = true;
            }
        } else {// que ambos esten vacios
            $(cargo[x]).attr("class", "form-control");
            $(abono[x]).attr("class", "form-control");

        }
    }




    if (sumaC > sumaA) {
        $('#diferencia').val((sumaC - sumaA).toFixed(2));
        document.getElementById('textD').innerHTML = 'Cargo es Mayor que Abono!';
        $('#diferencia').attr("class", "form-control is-invalid");
        $('#registro').attr("disabled", true);
    } else if (sumaA > sumaC) {
        $('#diferencia').val((sumaA - sumaC).toFixed(2));
        document.getElementById('textD').innerHTML = 'Abono es Mayor que Cargo!';
        $('#diferencia').attr("class", "form-control is-invalid");
        $('#registro').attr("disabled", true);
    } else {
        document.getElementById('textD').innerHTML = '';
        $('#diferencia').val(0);
        $('#diferencia').attr("class", "form-control is-valid");
        if (boleanInputValidacion === true) {
            $('#registro').attr("disabled", false);
        }
    }


}
function validacionInput(e) {
    boolean = false;
    var modal = e.currentTarget;

    var actual = $(modal).parent().parent();

    var padreTr = $(vista).parent().parent();

    var setearAtributoCargo = $(padreTr).find('> td input[id="cargo"]');
    var setearAtributoAbono = $(padreTr).find('> td input[id="abono"]');


}

function ID(id) {
    var v = $(id).val();

    lista(v);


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
    xmlhttp.open("GET", "Catalogo.jsp?id=" + id, true);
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



