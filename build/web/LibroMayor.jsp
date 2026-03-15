
<%@page import="javax.lang.model.element.Element"%>
<%@page import="ModeloDao.DaoDetalleTransaccion"%>
<%@page import="Entidades.Transaccion"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Entidades.Dettransaccion"%>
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
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Libro Mayor</title>
    </head>
    <body>


        <%@include file="encabezado.jsp" %><%--para llamar al menu e Inculirlo en esta vista --%>
        <main class="page-content">
            <div id="page-wrapper">

                <div class="container-fluid"><br/>
                    <div class="row">
                        <div class="col-md-12">

                            <div class="col-md-12 col-sm-12 col-xs-4">                     
                                <div class="panel panel-default">
                                    <div class="panel-heading">
                                        Libro Mayor
                                    </div>
                                    <div class="panel-body">

                                        <ul class="nav nav-tabs" id="myTab" role="tablist">

                                            <li class="nav-item">
                                                <a class="nav-link alert-success" id="profile-tab" data-toggle="tab" href="#profile" role="tab" aria-controls="profile" aria-selected="false">Filtro Cuenta</a>
                                            </li>
                                            <li class="nav-item">
                                                <a class="nav-link alert-success" id="contact-tab" data-toggle="tab" href="#contact" role="tab" aria-controls="contact" aria-selected="false">Filtro Nivel</a>
                                            </li>
                                        </ul>
                                        <div class="tab-content" id="myTabContent">

                                            <div class="tab-pane fade" id="profile" role="tabpanel" aria-labelledby="profile-tab">
                                                <hr>
                                                <div class="form-group col-md-3" style="text-align: left">
                                                    <button  type="button" class="btn btn-primary"  id="btnBuscar"><span class="fa fa-search"></span> Buscar Cuenta </button>
                                                </div>
                                               
                                                
                                                <div class="alert alert-info form-group col-md-12" role="alert">
                                                    <div class="col-md-2">
                                                        <label><a class="alert-info">Codigo :  </a>&nbsp; <a class="alert-info" id="cuenta" name="cuenta"></a>  </label>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <label><a  class="alert-info">Cuenta :</a>&nbsp;<a class="alert-info" id="nombre" name="nombre"></a></label>
                                                    </div>
                                                    


                                                </div>

                                                <div id="mayor">

                                                </div>


                                            </div>
                                            <div class="tab-pane fade " id="contact" role="tabpanel" aria-labelledby="contact-tab"><hr>


                                                <div  class="col-md-12">

                                                    <div class="form-group col-lg-2">
                                                        <label for="inicio" style=" margin-left: 7rem">
                                                            Desde
                                                        </label>
                                                        <input type="number"  style=" margin: 1rem; display:  block; font:'Fira Sans';"value="1" min="1" step="1" name="inicio" id="inicio"/>
                                                    </div>
                                                    <div class="form-group col-lg-2 ">
                                                        <label for="inicio"  style=" margin-left: 7rem">
                                                            Hasta
                                                        </label>
                                                        <input type="number"  style=" margin: 1rem; display:  block; font:'Fira Sans';"value="1" min="1" step="1" name="fin" id="fin"/>
                                                    </div>
                                                    <div class="form-group col-lg-1">
                                                        <br>
                                                        <button type="button" class="btn btn-primary" id="libromayor" name="libromayor"> <span class="fa fa-search"></span>Buscar</button>
                                                    </div>
                                                </div>



                                                <div id="libro">

                                                </div>


                                            </div>
                                        </div>



                                    </div> 

                                </div>


                            </div>
                        </div>    


                    </div>
                </div>
                <div class="modal fade" id="modalcuenta">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <div class="modal-header">
                                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                    <span aria-hidden="true">&times;</span></button>
                                <h4 class="modal-title">Catalogo de Cuentas</h4>
                            </div>
                            <div class="box-body">

                                <div class="row">
                                    <div class="col-sm-16">
                                        <div class="box">
                                            <div class="panel-body">
                                                <div class="table-responsive">
                                                    <div class="form-group">
                                                        <label for="inputState">Tipo Cuenta</label>
                                                        <select name="cuentas" id="cuentas"  onchange="ID(this)" class="form-control" >
                                                            <option  value="0" selected>Seleccionar</option>
                                                            <option value="1">Activo</option>
                                                            <option value="2">Pasivo</option>
                                                            <option value="3">Patrimonio</option>
                                                            <option value="4">Cta. De Orden Deudora</option>
                                                            <option value="5">Cta. De Cuenta Acreedora</option>
                                                            <option value="6">Cuenta de Cierre</option>
                                                            <option value="7">Cuentas de Orden</option>
                                                        </select>
                                                    </div>
                                                    <div id="primeraim" >

                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <!-- /.box -->
                                    </div>
                                    <!-- /.col -->
                                </div>
                            </div>
                        </div>
                        <!-- /.modal-content -->
                    </div>
                    <!-- /.modal-dialog -->
                </div>
            </div>
        </div>
    </div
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
<script src="resources/validacionesJS/ValidacionMayor.js" type="text/javascript"></script>
<script src="resources/src/bootstrap-input-spinner.js" type="text/javascript"></script>


<script>
                                                            $(function () {
                                                                $('#example1').DataTable()
                                                                $('#example2').DataTable({
                                                                    'paging': true,
                                                                    'lengthChange': false,
                                                                    'searching': false,
                                                                    'ordering': false,
                                                                    'info': false,
                                                                    'autoWidth': false
                                                                });
                                                            });


</script>
</body>
</html>
