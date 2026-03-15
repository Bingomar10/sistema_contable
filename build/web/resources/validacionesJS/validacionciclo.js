/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

$(document).ready(function () {
    $('#btnapertura').on('click', validacion);
});
function validacion(e) {
    var inicio = $('#inicio').val();
    var fin = $('#fin').val();


    if (inicio === "" || fin === "" || typeof inicio === 'undefined' || typeof fin === 'undefined') {
        swal("¡Error!", "Llenar Campos", "error");
    } else {
        var data;
        data = {
            'inicio': inicio,
            'fin': fin
        };

        $.ajax({
            url: "ServletCiclo",
            type: "POST",
            data: data,
            success: function (data) {
                var json = JSON.parse(data);
                var mensaje = json.mensaje;
                var primero = json.primero;
                if (primero === "INCORRECTO") {// VALIDAR LOS NIVELES
                    swal("¡Error!", mensaje, "error");
                } else if (primero === "CORRECTO") {// MOSTRAR LOS REGISTROS
                    window.location = "Apertura.jsp";
                    
                    swal("¡Exito!", "" + mensaje, "success");
                }

            }
        });
    }
}