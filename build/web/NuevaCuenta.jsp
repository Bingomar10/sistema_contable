<%@page import="ModeloDao.DaoCuenta"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Entidades.Cuentas"%>
<%@page import="java.io.File"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="resources/bootstrap/css/bootstrap.min.css">
        <link rel="stylesheet" href="resources/bootstrap/font-awesome/css/font-awesome.min.css">    
        <link href="https://fonts.googleapis.com/css?family=Raleway:100,300,400,500" rel="stylesheet">
        <!--validator-->
        <link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrapvalidator/src/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrap/css/diseño.css" rel="stylesheet" type="text/css"/>
        <link href="resources/tablas/datatables.net-bs/css/dataTables.bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <title>Nueva Cuenta</title>
    </head>
    <body>
        
        <%
            Cuentas cuent= (Cuentas) request.getAttribute("cuentas");
            
        %>
        <%@include file="encabezado.jsp" %><%--para llamar al menu e Inculirlo en esta vista --%>
        <main class="page-content">
            <div id="page-wrapper">

                <div class="container-fluid"><br/>
                    <div class="row">
                        <div class="col-md-12">

                            <div class="col-md-4 col-sm-12 col-xs-4">                     
                                <div class="panel panel-default">
                                    <div class="panel-heading">
                                        Agregar Cuenta
                                    </div>
                                    <div class="panel-body">
                                        <form id="frm-cuenta" method="post">
                                            <div id="morris-line-chart">
                                                <div class="form-group">
                                                    <label for="codigo">
                                                        Codigo
                                                    </label>
                                                    <input  type="text" class="form-control"  readonly="readonly"

                                                            name="codigo"  id="codigo"/>
                                                </div>



                                                <div class="form-group">
                                                    <label for="descripcion">
                                                        Nombre Cuenta
                                                    </label>
                                                    <input type="text" onkeyup="javascript:this.value = this.value.toUpperCase();" class="form-control" name="descripcion" id="descripcion" />
                                                </div>
                                                <div class="form-group form-check" hidden id="div-toogle" >
                                                    <label for="tipo">
                                                        Cuenta Tipo R
                                                    </label>
                                                    <div class="form-group form-check" id="div_R">
                                                        <label>No</label>
                                                        <label class="switch">
                                                            <input type="checkbox" name="cuentaR" id="cuentaR">
                                                            <span class="slider round"></span>
                                                        </label>
                                                        <label>Si</label>
                                                    </div>
                                                </div>


                                                <button  type="submit" id="registrar" class="btn btn-primary pull-right"><span class="fa fa-save"></span> Registrar</button>



                                                <button id="limpiar" name="limpiar" type="reset" class="btn btn-warning"><span class="fa fa-dedent"></span> Limpiar</button>

                                            </div>

                                        </form>

                                    </div>

                                </div>
                            </div>    

                            <div class="col-md-8">
                                <!-- Advanced Tables -->
                                <div class="panel panel-default">
                                    <div class="panel-heading">
                                        Catalogo de Cuentas
                                    </div>
                                    <div class="panel-body">
                                        <div class="table-responsive">
                                            <div class="form-group">
                                                <label for="inputState">Tipo Cuenta</label>
                                                <select name="cuentas"  onchange="obtenervalor(this)" class="form-control" >
                                                    <option  value="0" selected>Seleccionar</option>
                                                    <option value="1">Activo</option>
                                                    <option value="2">Pasivo</option>
                                                    <option value="3">Patrimonio</option>
                                                    <option value="4">Cta. De Resultado Deudora</option>
                                                    <option value="5">Cta. De Resultado Acreedora</option>
                                                    <option value="6">Cuenta de Cierre</option>
                                                    <option value="7">Cuentas de Orden Deudor</option>
                                                    <option value="8">Cuentas de Orden Acreedor</option>
                                                </select>
                                            </div>
                                            <div id="primeraim" >

                                            </div>

                                        </div>

                                    </div>
                                </div>
                                <!--End Advanced Tables -->
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </main>
    <%@include file="footer.jsp" %>
    <!-- /#page-content-wrapper -->
    <script src="resources/jquery/jquery-3.4.0.min.js" type="text/javascript"></script>
    <script src="resources/bootstrap/js/bootstrap.min.js"></script>
    <script src="resources/tablas/scrolltable.js" type="text/javascript"></script>

    <!--validator-->
    <script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.min.js" type="text/javascript"></script>
    <script src="resources/dist/js/validacionesformularios.js" type="text/javascript"></script>
    <!--sweet alert-->
    <script src="resources/sweetalert-master/docs/assets/sweetalert/sweetalert.min.js" type="text/javascript"></script>
    <script src="resources/tablas/datatables.net/js/jquery.dataTables.min.js" type="text/javascript"></script>
    <script src="resources/tablas/datatables.net-bs/js/dataTables.bootstrap.min.js" type="text/javascript"></script>
    <script src="resources/dist/js/diseño.js" type="text/javascript"></script>
    <script src="resources/validacionesJS/valCuentas.js" type="text/javascript"></script>
    <script src="resources/jquery/Formularios.js" type="text/javascript"></script>

    <script>
                                                    $(function () {
                                                        $('#example1').DataTable()
                                                        $('#example2').DataTable({
                                                            'paging': true,
                                                            'lengthChange': false,
                                                            'searching': false,
                                                            'ordering': true,
                                                            'info': true,
                                                            'autoWidth': false
                                                        });
                                                    });
    </script>
</body>
</html>

