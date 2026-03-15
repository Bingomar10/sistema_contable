/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


$(document).ready(function () {
    
    $('#frm-cuenta').bootstrapValidator({
        message: 'Este valor no es valido',
        feedbackIcons: {
            
            valid: 'glyphicon glyphicon-ok',

            invalid: 'glyphicon glyphicon-remove',

            validating: 'glyphicon glyphicon-refresh'

        },
        fields: {
            descripcion: {
                validators: {
                    notEmpty: {
                        message: 'Ingresar Descripcion de Cuenta'
                    }, stringLength: {
                        min: 3,
                        max: 100,
                        message: 'Maximo debe contener minimo 3 Catacteres'
                    },
                    regexp: {
                        regexp: /^[A-Za-z\s\ñ\Ñ]*$/,
                        message: 'Caracter invalido'
                    }
                }
            }
           
        }
    });
    $('#frm-diario').bootstrapValidator({
        message: 'Este valor no es valido',
        feedbackIcons: {
            
            valid: 'glyphicon glyphicon-ok',

            invalid: 'glyphicon glyphicon-remove',

            validating: 'glyphicon glyphicon-refresh'

        },
        fields: {
            referencia: {
                validators: {
                    notEmpty: {
                        message: 'Ingresar Descripcion de Cuenta'
                    }, stringLength: {
                        min: 3,
                        max: 1000,
                        message: 'Minimo 3 Catacteres'
                    }
                }
            }
           
        }
    });
    
});