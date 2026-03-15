
<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="ModeloDao.DaoDetalleTransaccion"%>
<%@page import="ModeloDao.DaoTrasaccion"%>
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
        DaoDetalleTransaccion daodetalle = new DaoDetalleTransaccion();
        listaDetT = (ArrayList<Dettransaccion>) daodetalle.obtenerlista();

        ArrayList<Transaccion> listaTra = null;
        DaoTrasaccion daotra = new DaoTrasaccion();
        listaTra = (ArrayList<Transaccion>) daotra.listaTransacciones();


    %>

    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista Partidas</title>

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
                <div class="container-fluid">
                    <div class="row">

                        <div class="col-md-12">
                            <div class="row">
                                <!--TABLA-->
                                <div class="col-md-12 col-xs-4">
                                    <!-- Advanced Tables -->
                                    <%                                        if (listaTra.size() > 0) {
                                    %>


                                    <div class="panel panel-default">
                                        <div class="panel-heading">
                                            Listado de Partidas
                                        </div>
                                        <div class="panel-body">
                                            <%
                                                int contador = 0;
                                                for (Transaccion detalles : listaTra) {
                                                    contador++;
                                            %>
                                            <div class="row">
                                                <div class="alert alert-info form-group col-md-12" role="alert">
                                                    <div class="col-md-10">
                                                        <label><a class="alert-info">Referencia :  </a>&nbsp;<%=detalles.getDescripcion()%> </label>
                                                    </div>
                                                    <div class="col-md-10">
                                                        <label><a class="alert-info">Fecha :  </a>&nbsp;<%=detalles.getFecha()%> </label>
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
                                                            <%                                                            
                                                                if (detalles.getId() == deta.getTransaccion().getId()) {
                                                                    double CargoD = Double.parseDouble(String.valueOf(deta.getCargo()));
                                                                    double AbonoD = Double.parseDouble(String.valueOf(deta.getAbono()));
                                                                    DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
                                                                    simbolo.setDecimalSeparator('.');
                                                                    simbolo.setGroupingSeparator(',');
                                                                    DecimalFormat formato = new DecimalFormat("###,##0.00", simbolo);
                                                            %>
                                                            <tr>
                                                                <th><%=deta.getCuentas().getCuenta()%></th>
                                                                <th><%=deta.getCuentas().getNombre()%></th>
                                                                <%
                                                                    if (CargoD != 0) {
                                                                %>
                                                                <th>$<%=formato.format(deta.getCargo())%></th>   
                                                                <%} else {%>
                                                                <th></th>   
                                                                <%}%>


                                                                <%
                                                                    if (AbonoD != 0) {
                                                                %>

                                                                <th>$<%=formato.format(deta.getAbono())%></th>
                                                                <%} else {%>
                                                                <th></th>   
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

    </script>

</html>