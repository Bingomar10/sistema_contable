


<%@page import="java.text.SimpleDateFormat"%>
<%@page import="Entidades.Dettransacciones"%>
<%@page import="java.util.List"%>
<%-- 
    Document   : consultar_libro_diario
    Created on : 01-ene-2022, 15:14:44
    Author     : Admin
--%>


<%@page import="ModeloDao.DaoVistaLD"%>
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
        List<Dettransaccion> listaDetT = null;

        List<Transaccion> listaTra = null;

        Transaccion tras = null;
        tras = (Transaccion) request.getAttribute("transaccion");
         SimpleDateFormat data = new SimpleDateFormat("dd-MM-yyyy");
           String b1 = request.getParameter("patidasDiarias");
            String b2 = request.getParameter("libroMayor");
           
            if (b1 != null) {
                b1 = "libroDiario";
            } else if (b2 != null) {
                b2 = "libroMayor";
            }

    %>

    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
         <% if (b1 == "libroDiario") {  %>
        <title>LIBRO DIARIO</title>
       <%}%>
       
        <% if (b2 == "libroMayor") {  %>
        <title>LIBRO MAYOR</title>
       <%}%>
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
        <%              String t1;

            t1 = request.getParameter("id");

            DaoVistaLD libroDiario = new DaoVistaLD();
            listaTra = libroDiario.obtenerTrans(Integer.parseInt(t1));
          
        %>
        <%@include file="encabezado.jsp" %><%--para llamar al menu e Inculirlo en esta vista --%>
        <main class="page-content">

            <div id="page-wrapper">
                <% if (b1 == "libroDiario") {  %>
                <div class="container-fluid"><br/>
                    <div class="row">

                        <!--TABLA-->
                        <div class="col-md-14 col-sm-12 col-xs-4">
                            <!-- Advanced Tables -->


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
                                                        listaDetT = libroDiario.obtnerDetra(detalles.getId());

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

                            </div>
                        </div>

                    </div>
                    <%}%>

                    <% if (b2 == "libroMayor") {  %>
                    <div class="panel panel-default">
                       <div class="panel-heading">
                                    LIbro Mayor
                         </div>
                    </div>

                    <%    int folio = 0;
                        for (Cuentas elem : libroDiario.obtenerlistaCuentasmayor(Integer.parseInt(t1))) {
                            if (libroDiario.obtenerlistaDetalleTransacciones(elem.getCuenta(),Integer.parseInt(t1)).size() != 0) {

                                folio++;
                    %>
                    <br>
                  
                    <div class="alert alert-info form-group col-md-12" role="alert">
                       
                        <div class="col-md-2">
                            <label><a class="alert-info">Codigo :  </a>&nbsp;<%=elem.getCuenta()%> </label>
                        </div>
                        <div class="col-md-3">
                            <label><a  class="alert-info">Cuenta :</a>&nbsp;<%=elem.getNombre()%></label>
                        </div>
                        <div class="col-md-7">
                            <label style=" margin-left: 50rem"><a class="alert-info">Folio :</a>&nbsp;<%=folio%></label>
                        </div>


                    </div>

                    <table    class="table table-striped">
                        <thead>
                            <tr>
                                <th>N° Partida</th> 
                                <th>Fecha</th>
                                <th>Concepto</th>
                                <th>Debe</th>
                                <th>Haber</th>
                                <th>Saldo</th>
                            </tr>
                        </thead>
                        <tbody>

                            <%                double suma = 0;
                                DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
                                simbolo.setDecimalSeparator('.');
                                simbolo.setGroupingSeparator(',');
                                DecimalFormat formato = new DecimalFormat("###,##0.00", simbolo);

                                for (Dettransacciones det : libroDiario.obtenerlistaDetalleTransacciones(elem.getCuenta(),Integer.parseInt(t1))) {
                                    double CargoD = Double.parseDouble(String.valueOf(det.getCargo()));
                                    double AbonoD = Double.parseDouble(String.valueOf(det.getAbono()));


                            %>
                            <tr class="tr1">


                                <td ><%=det.getTransaccion().getPartida()%></td>
                                <td id="fecha"><%=data.format(det.getTransaccion().getFecha())%></td>
                                <td id="concepto"><%=det.getTransaccion().getDescripcion()%></td>

                                <%

                                    if (CargoD != 0) {
                                %>
                                <td id="debe">$<%=formato.format(det.getCargo())%></td>
                                <%} else {%>
                                <td id="debe"><%=""%></td>
                                <%}%>


                                <%
                                    if (AbonoD != 0) {
                                %>
                                <td id="haber">$<%=formato.format(det.getAbono())%></td>
                                <%} else {%>
                                <td id="haber"><%=""%></td>
                                <%}%>

                                <%
                                    if (det.getCuentas().getSaldo().equals("DEUDORA")) {
                                %>

                                <%
                                    if (CargoD != 0) {
                                        suma += CargoD;
                                %>
                                <%} else if (AbonoD != 0) {
                                    suma -= AbonoD;
                                %>
                                <%}%>

                                <%
                                } else if (det.getCuentas().getSaldo().equals("ACREEDORA")) {
                                %>
                                <%
                                    if (AbonoD != 0) {
                                        suma += AbonoD;
                                %>
                                <%} else if (CargoD != 0) {
                                    suma -= CargoD;
                                %>
                                <%}%>
                                <%}%>
                                <td id="saldo">$<%=formato.format(suma)%></td>
                            </tr>
                            <%}%>
                        </tbody>
                    </table>



                    <%}
    }%>



                    <%}%>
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