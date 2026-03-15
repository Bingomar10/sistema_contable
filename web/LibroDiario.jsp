
<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.Date"%>
<%@page import="Entidades.Dettransaccion"%>
<%@page import="Entidades.Transaccion"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="Entidades.Cuentas"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <%
        ArrayList<Dettransaccion> listaDetT = null;
        listaDetT = (ArrayList<Dettransaccion>) request.getAttribute("ListaDetalle");

        ArrayList<Transaccion> listaTra = null;
        listaTra = (ArrayList<Transaccion>) request.getAttribute("ListaTra");

        Transaccion tras = null;
        tras = (Transaccion) request.getAttribute("transaccion");

    %>

    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>LIBRO DIARIO</title>

        <link rel="stylesheet" href="resources/bootstrap/css/bootstrap.min.css">
        <link rel="stylesheet" href="resources/bootstrap/font-awesome/css/font-awesome.min.css">  
        <link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrapvalidator/src/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
        <link href="https://fonts.googleapis.com/css?family=Raleway:100,300,400,500" rel="stylesheet">
        <!--validator-->
        <script src="resources/bootstrapvalidator/src/js/bootstrapValidator.js" type="text/javascript"></script>
        <link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrapvalidator/src/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrap/css/diseño.css" rel="stylesheet" type="text/css"/>
        <link href="resources/tablas/datatables.net-bs/css/dataTables.bootstrap.min.css" rel="stylesheet" type="text/css"/>

    </head>
    <body>
        <%@include file="encabezado.jsp" %><%--para llamar al menu e Inculirlo en esta vista --%>
        <main class="page-content">
            <div id="page-wrapper">
                <div class="container-fluid"><br/>
                    <div class="row">
                        <div class="col-md-12">
                            <div class="row">
                                <!--TABLA-->
                                <div class="col-md-14 col-sm-12 col-xs-4">
                                    <!-- Advanced Tables -->
                                    <div class="panel panel-default">
                                        <div class="panel-heading">
                                            Libro Diario
                                        </div>
                                        <div class="panel-body">


                                            <div class="table-responsive">
                                                <form  id="frm-diario"  method="post">
                                                    <div class="form-group">
                                                        <div class="form-group col-md-7 ">
                                                            <label for="referencia">
                                                                REFERENCIA
                                                            </label>
                                                            <input type="text"  id="referencia" class="form-control" name="referencia" id="referencia" required/>

                                                        </div>
                                                        <div class="form-group col-md-3 ">
                                                            <label for="fecha">
                                                                FECHA
                                                            </label>
                                                            <input type="date" class="form-control" value="<%=tras.getFecha()%>" name="fecha" id="fecha"/>
                                                        </div>
                                                        <div class="form-group col-md-2">

                                                            <label for="partida" style=" margin-left: 20%">
                                                                PARTIDA No
                                                            </label>
                                                            <div  name="partida"  class=" form-control"id="partida" style="text-align: center" ><%=tras.getPartida()%></div>
                                                        </div>
                                                    </div>



                                                    <div id="tbl">
                                                        <button  type="button" class="btn btn-primary" id="btnagregar"><span class="fa fa-plus"></span>
                                                            Agregar Fila
                                                        </button>
                                                        <table   id="example" class="table" name="tablaTransacciones">
                                                            <thead>
                                                                <tr >

                                                                    <th style=" text-align:  center">Acciones</th>
                                                                    <th style=" text-align:  center">Cuenta</th>
                                                                    <th style=" text-align:  center">Nombre</th>
                                                                    <th style=" text-align:  center">Cargo</th>
                                                                    <th style=" text-align:  center">Abono</th>
                                                                </tr>
                                                            </thead>
                                                            <tbody id="tbody">

                                                            </tbody> 
                                                        </table>
                                                        <div class="form-group col-md-12">
                                                            <div class="form-group col-md-6" ></div>
                                                            <div class="alert alert-success form-group col-md-6">

                                                                <div class="form-group col-md-2" style="text-align: right">
                                                                    <label for="codigo">
                                                                        TOTAL
                                                                    </label>
                                                                </div>
                                                                <div class="form-group col-md-5 ">
                                                                    <input type="text" class="form-control" id="tcargo"  readonly/>
                                                                </div>
                                                                <div class="form-group col-md-5 ">
                                                                    <input type="text" class="form-control" id="tabono"  readonly/>
                                                                </div>
                                                                <hr>
                                                                <div class="form-group col-md-2" style="text-align: right">
                                                                    <label for="codigo" >
                                                                        DIFERENCIA
                                                                    </label>
                                                                </div>
                                                                <div class="form-group col-md-8">

                                                                    <div class="form-group col-md-8">
                                                                        <input type="text" class="form-control" id="diferencia"  readonly/>
                                                                    </div>
                                                                    <label id="textD"></label>
                                                                </div>


                                                                <button  type="button"  id="registro" class="btn btn-primary pull-right"><span class="fa fa-save"></span>  Registrar Transaccion</button>


                                                            </div>
                                                        </div>

                                                    </div><!-- DIV TBL -->
                                                </form>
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
                                </div>
                            </div>
                        </div>
                       
                            <!--TABLA-->
                            <div class="col-md-14 col-sm-12 col-xs-4">
                                <!-- Advanced Tables -->
                                <%
                                    if (listaTra.size() > 0) {
                                %>


                                <div class="panel panel-default">
                                    <div class="panel-heading">
                                        Partidas Diarias
                                    </div>
                                    <div class="panel-body">
                                        <%
                                            int contador = 0;
                                            for (Transaccion detalles : listaTra) {
                                                contador++;
                                                DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
                                                simbolo.setDecimalSeparator('.');
                                                simbolo.setGroupingSeparator(',');
                                                DecimalFormat formato = new DecimalFormat("###,##0.00", simbolo);

                                        %>

                                        <div class="row">
                                            <div class="alert alert-info form-group col-md-12" role="alert">
                                                <div class="col-md-10">
                                                    <label><a class="alert-info">Enunciado :  </a>&nbsp;<%=detalles.getDescripcion()%> </label>
                                                </div>
                                                <div class="col-md-2">
                                                    <label style=" margin-left: 5rem"><a class="alert-info">Partida N°</a>&nbsp;<%=contador%></label>
                                                </div>
                                            </div>
                                            <div class="col-md-12">
                                                <table   id="example2" class="table table-striped">
                                                    <thead>
                                                        <tr>
                                                            <th>Codigo</th>
                                                            <th>Cuenta</th>
                                                            <th>Cargo</th>
                                                            <th>Abono</th>
                                                        </tr>
                                                    </thead>
                                                    <tbody>
                                                        <%
                                                            for (Dettransaccion deta : listaDetT) {

                                                        %>
                                                        <%   if (detalles.getId() == deta.getTransaccion().getId()) {
                                                                double CargoD = Double.parseDouble(String.valueOf(deta.getCargo()));
                                                                double AbonoD = Double.parseDouble(String.valueOf(deta.getAbono()));
                                                        %>
                                                        <tr>
                                                            <td><%=deta.getCuentas().getCuenta()%></td>
                                                            <td><%=deta.getCuentas().getNombre()%></td>
                                                            <%
                                                                if (CargoD != 0) {
                                                            %>
                                                            <td>$<%=formato.format(deta.getCargo())%></td>   
                                                            <%} else {%>
                                                            <td></td>   
                                                            <%}%>


                                                            <%
                                                                if (AbonoD != 0) {
                                                            %>

                                                            <td>$<%=formato.format(deta.getAbono())%></td>
                                                            <%} else {%>
                                                            <td></td>   
                                                            <%}%>

                                                        </tr>

                                                        <%}%>
                                                        <%}%>


                                                    </tbody>
                                                </table>

                                                <%}%>
                                            </div>
                                        </div>
                                    </div>
                                    <%}%>

                                </div>
                            </div>
                        
                    </div>
                </div>
        </main>
    </body>

    <%@include file="footer.jsp" %>
    <!-- /#page-content-wrapper -->
    <script src="resources/jquery/jquery-3.4.0.min.js" type="text/javascript"></script>
    <script src="resources/bootstrap/js/bootstrap.min.js"></script>
    <script src="resources/tablas/scrolltable.js" type="text/javascript"></script>

    <!--validator-->
    <script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.min.js" type="text/javascript"></script>
    <script src="resources/dist/js/validacionesformularios.js" type="text/javascript"></script>
    <script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.js" type="text/javascript"></script>
    <script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.min.js" type="text/javascript"></script>
    <script src="resources/bootstrapvalidator/src/js/bootstrapValidator.js" type="text/javascript"></script>
    <!--sweet alert-->
    <script src="resources/sweetalert-master/docs/assets/sweetalert/sweetalert.min.js" type="text/javascript"></script>
    <script src="resources/tablas/datatables.net/js/jquery.dataTables.min.js" type="text/javascript"></script>
    <script src="resources/tablas/datatables.net-bs/js/dataTables.bootstrap.min.js" type="text/javascript"></script>
    <script src="resources/dist/js/diseño.js" type="text/javascript"></script>
    <script src="resources/validacionesJS/validacion.js" type="text/javascript"></script>
    <script src="resources/jquery/Formularios.js" type="text/javascript"></script>
    <script>
                                                                                        $(function () {
                                                                                            $('#example1').DataTable()
                                                                                            $('#example2').DataTable({
                                                                                                'paging': false,
                                                                                                'lengthChange': false,
                                                                                                'searching': false,
                                                                                                'ordering': false,
                                                                                                'info': false,
                                                                                                'autoWidth': false
                                                                                            });
                                                                                        });
                                                                                        // Tooltips Initialization
                                                                                        $(function () {
                                                                                            $('[data-toggle="tooltip"]').tooltip()
                                                                                        })

    </script>

</html>