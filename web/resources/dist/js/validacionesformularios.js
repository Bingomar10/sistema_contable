/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
$(document).ready(function () {

    /*Al presionar el boton limpiar se quitan lo input pintados*/
    $("#limpiar").on("click", function () {
        $('.form-group').removeClass('has-success has-error');
        $('.glyphicon ').remove();
        $('.help-block').text("");
    });
    
    
    //Validacion de formulario de ingresar cuentas
     
    
    
    /*validacion del formulario categorias*/
    $('#frmDiario').bootstrapValidator({

        message: 'Este valor no es valido' ,feedbackIcons: {valid: 'glyphicon glyphicon-ok',invalid: 'glyphicon glyphicon-remove',validating: 'glyphicon glyphicon-refresh'},
        
        fields: {

            referencia: {
                validators: {
                    notEmpty: {
                        message: 'Ingrese el nombre de la Categoria'
                    }, stringLength: {
                        min: 6,
                        max: 30,
                        message: 'Maximo debe contener 50 caracteres y minimo 6'
                    },
                    regexp: {
                        regexp: /^[A-Za-z\s\ñ\Ñ]*$/,
                        message: 'Ingrese solo letras'
                    }
                }
            }
        }
    });


    /*validacion del formulario productos*/
    $('#form-producto').bootstrapValidator({
        message: 'Este valor no es valido',
        feedbackIcons: {

            valid: 'glyphicon glyphicon-ok',

            invalid: 'glyphicon glyphicon-remove',

            validating: 'glyphicon glyphicon-refresh'

        },
        fields: {
            nombre: {
                validators: {
                    notEmpty: {
                        message: 'Ingrese el nombre del producto'
                    }, stringLength: {
                        min: 3,
                        max: 30,
                        message: 'Maximo debe contener 50 caracteres y minimo 3'
                    },
                    regexp: {
                        regexp: /^[A-Za-z\s\ñ\Ñ]*$/,
                        message: 'Caracter invalido'
                    }
                }
            },
            idcategoria: {
                validators: {
                    notEmpty: {
                        message: 'Seleccione una categoria'
                    }
                }
            },
            descripcion: {
                validators: {
                    notEmpty: {
                        message: 'Ingrese una descripción del producto'
                    }, stringLength: {
                        min: 10,
                        max: 300,
                        message: 'Maximo debe contener 300 caracteres y minimo 10'
                    },
                    regexp: {
                        regexp: /^[A-Za-z\s\ñ\Ñ]*$/,
                        message: 'Caracter invalido'
                    }
                }
            },
            precioventa: {
                validators: {
                    notEmpty: {
                        message: 'El precio de venta del producto es requerido'
                    }, stringLength: {
                        min: 1,
                        max: 5,
                        message: 'El precio de venta ingresado es invalido'
                    },
                    regexp: {
                        regexp: /^[0-9\.]*$/,
                        message: 'Ingrese solo numeros'

                    }
                }
            }
        }
    });

    /*fin validaciones*/
});

