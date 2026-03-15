<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="java.math.RoundingMode"%>
<%@page import="java.util.List"%>
<%@page import="Entidades.Dettransacciones"%>
<%@page import="ModeloDao.DaoDettransacciones"%>
<%@page import="Entidades.EstadoDeResultados"%>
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
        DaoDettransacciones daoDet = new DaoDettransacciones();
        List<Cuentas> lstDeud = daoDet.lstaCuenDeud();
        List<Cuentas> lstRDeud = daoDet.lstaCuenRDeud();//SALDO ACREEDOR
        List<Cuentas> lstAcre = daoDet.lstaCuentAcreed();
        List<Cuentas> lstRAcre = daoDet.lstaCuentRAcreed();//SALDO DEUDOR
        BigDecimal totC = BigDecimal.ZERO;//total cargo
        BigDecimal totA = BigDecimal.ZERO;//total abono
        BigDecimal totalD = BigDecimal.ZERO;//total saldo deudor
        BigDecimal totalA = BigDecimal.ZERO;//total saldo acreedor
        int anchoCuent = 300;
        int altoCuent = 10;
        String sangria = "50px";
        
        
        DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
        simbolo.setDecimalSeparator('.');
        simbolo.setGroupingSeparator(',');
        DecimalFormat f = new DecimalFormat("###,##0.00", simbolo);
        
    %>
    
    <style>
        table td:nth-child(2) {<%-- alineando el texto de la segunda columna a la derecha --%>
            text-align: right;
          }
        table td:nth-child(3) {<%-- alineando el texto de la tercera columna a la derecha --%>
            text-align: right;
          }
        table td:nth-child(4) {<%-- alineando el texto de la cuarta columna a la derecha --%>
            text-align: right;
          }
        table td:nth-child(5) {<%-- alineando el texto de la quinta columna a la derecha --%>
            text-align: right;
          }
    </style>
    
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Balanza de Comprobacion</title>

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

                                    <div class="panel panel-default">
                                        <div class="panel-heading">
                                            BALANZA DE COMPROBACIÓN DE SALDOS
                                        </div>
                                        <div class="panel-body">
                                            <div class="row">
                                                <div class="col-md-12" >
                                                    <table   id="example2" class="table table-striped">
                                                        <thead>
                                                            <tr>
                                                                <th style="text-align: center">CUENTA</th>
                                                                <th style="text-align: center">CARGO</th>
                                                                <th style="text-align: center">ABONO</th>
                                                                <th style="text-align: center">DEUDOR</th>
                                                                <th style="text-align: center">ACREEDOR</th>
                                                            </tr>
                                                        </thead>
                                                        <tbody>
                                                            <%for(Cuentas c: lstDeud){//SALDO DEUDOR
                                                                BigDecimal temporal = BigDecimal.ZERO;
                                                                temporal = daoDet.obtCuentDeudor(c.getCuenta());
                                                                BigDecimal tempC = daoDet.obteTotaCarg(c.getCuenta());
                                                                BigDecimal tempA = daoDet.obteTotaAbon(c.getCuenta());
                                                                if(BigDecimal.ZERO.compareTo(temporal) < 0){
                                                                totC = totC.add(tempC).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totA = totA.add(tempA).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totalD = totalD.add(temporal).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                            %>
                                                                <tr>
                                                                    <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>"><%=c.getNombre()%></td>
                                                                    <td class="right" ><%=f.format(tempC)%></td>
                                                                    <td class="right" ><%=f.format(tempA)%></td>
                                                                    <td class="right" ><%=f.format(temporal)%></td> 
                                                                    <td></td>
                                                                </tr>
                                                            <%}}%>
                                                            
                                                            <%for(Cuentas cRA:lstRAcre){//SALDO DEUDOR
                                                                BigDecimal temporal = BigDecimal.ZERO;
                                                                temporal = daoDet.obtCuentDeudor(cRA.getCuenta());
                                                                if(BigDecimal.ZERO.compareTo(temporal) < 0){
                                                                BigDecimal tempC = daoDet.obteTotaCarg(cRA.getCuenta());
                                                                BigDecimal tempA = daoDet.obteTotaAbon(cRA.getCuenta());
                                                                totC = totC.add(tempC).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totA = totA.add(tempA).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totalD = totalD.add(temporal).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                            %>
                                                                <tr>
                                                                    <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>"><%=cRA.getNombre()%></td>
                                                                    <td class="right" ><%=f.format(tempC)%></td>
                                                                    <td class="right" ><%=f.format(tempA)%></td>
                                                                    <td><%=f.format(temporal)%></td> 
                                                                    <td></td>
                                                                </tr>
                                                            <%}}%>
                                                           
                                                            <%for(Cuentas cA: lstAcre) {//SALDO ACREEDOR
                                                            BigDecimal temporal = BigDecimal.ZERO;
                                                                temporal = daoDet.obtCuentAcreedor(cA.getCuenta());
                                                                if(BigDecimal.ZERO.compareTo(temporal) < 0){
                                                                BigDecimal tempC = daoDet.obteTotaCarg(cA.getCuenta());
                                                                BigDecimal tempA = daoDet.obteTotaAbon(cA.getCuenta());
                                                                totC = totC.add(tempC).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totA = totA.add(tempA).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totalA = totalA.add(temporal).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                            %>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>"><%=cA.getNombre()%></td>
                                                                <td class="right" ><%=f.format(tempC)%></td>
                                                                <td class="right" ><%=f.format(tempA)%></td>
                                                                <td></td> 
                                                                <td><%=f.format(temporal)%></td>
                                                            </tr>
                                                            <%}}%>
                                                            
                                                            <%for(Cuentas cRD: lstRDeud) {//SALDO ACREEDOR
                                                                BigDecimal temporal = BigDecimal.ZERO;
                                                                temporal = daoDet.obtCuentAcreedor(cRD.getCuenta());
                                                                if(BigDecimal.ZERO.compareTo(temporal) < 0){
                                                                BigDecimal tempC = daoDet.obteTotaCarg(cRD.getCuenta());
                                                                BigDecimal tempA = daoDet.obteTotaAbon(cRD.getCuenta());
                                                                totC = totC.add(tempC).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totA = totA.add(tempA).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                                totalA = totalA.add(temporal).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
                                                            %>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>"><%=cRD.getNombre()%></td>
                                                                <td class="right" ><%=f.format(tempC)%></td>
                                                                <td class="right" ><%=f.format(tempA)%></td>
                                                                <td></td> 
                                                                <td><%=f.format(temporal)%></td>
                                                            </tr>
                                                            <%}}%>
                                                            <tr>
                                                                <td style="padding-left:150px" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>"><H4>TOTAL: </H4></td>
                                                                <td><H4><%=f.format(totC)%></H4></td> 
                                                                <td><H4><%=f.format(totA)%></H4></td>
                                                                <td><H4><%=f.format(totalD)%></H4></td> 
                                                                <td><H4><%=f.format(totalA)%></H4></td>
                                                            </tr>
                                                        </tbody>
                                                    </table>
                                                </div>
                                            </div>
                                        </div>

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