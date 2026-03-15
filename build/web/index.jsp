<%@page import="ModeloDao.DaoTrasaccion"%>
<%@page import="ModeloDao.DaoCuenta"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="resources/bootstrap/css/bootstrap.min.css">
        <link rel="stylesheet" href="resources/bootstrap/font-awesome/css/font-awesome.min.css">    
        <link href="https://fonts.googleapis.com/css?family=Raleway:100,300,400,500" rel="stylesheet">
        <link href="resources/bootstrap/css/diseño.css" rel="stylesheet" type="text/css"/>

        <title>Inicio| Sistema Contable</title>

    </head>
    <body>


        <%@include file="encabezado.jsp"%>
        <%
            DaoCiclo daociclo = new DaoCiclo();
            DaoCuenta daocuenta = new DaoCuenta();
            DaoTrasaccion daotra = new DaoTrasaccion();
        %>


        <main class="page-content">


            <div class="row">
                <div class="panel-body">


                    <!-- small box -->
                     <div class="col-lg-3 col-xs-6">
                        <!-- small box -->
                        <div class="small-box bg-orange">
                            <div class="inner">
                                <% if (daociclo.ListaCiclos().isEmpty()) {%>
                                <h4><b>No se ha</b></h4>
                                <h4><b>iniciado un ciclo</b></h4>
                                <%} else {%>
                                <h4><b><%=daociclo.ListaCiclos().get(0).getInicio()%></b></h4>                                          
                                <h4><b><%=daociclo.ListaCiclos().get(0).getFin()%></b></h4><br><br>
                                <%}%>
                                <p>Último Ciclo de Operación</p><br>
                            </div>
                            <div class="icon">
                                <i class="fa fa-calendar-plus-o"></i>
                            </div>

                        </div>
                    </div> 
                    <!-- ./col -->
                    <div class="col-lg-3 col-xs-6">
                        <!-- small box -->
                        <div class="small-box bg-green">
                            <div class="inner">
                                <h3><%=daotra.obtenerlistaTransacciones().size()%></h3><br>
                                <p>Total Partidas del <br> Ciclo Actual</p>
                            </div>
                            <div class="icon">
                                <i class="fa fa-book"></i>
                            </div>
                        </div>
                    </div>
                    <!-- ./col -->
                    
                   
                    <div class="col-lg-3 col-xs-6">
                        <!-- small box -->
                        <div class="small-box bg-aqua">
                            <div class="inner">
                                <h3><%=daocuenta.obtenerlistaCuentas().size()%></h3><br><br>
                                <p>Total de Cuentas</p>
                            </div>
                            <div class="icon">
                                <i class="fa fa-server"></i>
                            </div>

                        </div>
                    </div>
                    <div class="col-lg-3 col-xs-6">
                        <!-- small box -->
                        <div class="small-box bg-verdeaqua">
                            <div class="inner">
                                <h3><%=daociclo.ListaCiclosTodos().size()%></h3><br>
                                <p>Total Ciclos <br>Registados</p>
                            </div>
                            <div class="icon">
                                <i class="fa fa-list-alt"></i>
                            </div>
                        </div>
                    </div>
                </div>

            </div>


        </main>
        <!-- page-content" -->
        <!--footer exportado-->
        <%@include file="footer.jsp" %>
        <!-- /#page-content-wrapper -->
        <script src="resources/jquery/jquery-3.4.0.min.js" type="text/javascript"></script>
        <script src="resources/bootstrap/js/bootstrap.min.js"></script>
        <script src="resources/dist/js/diseño.js" type="text/javascript"></script>
        <script src="resources/dist/js/reloj.js" type="text/javascript"></script>

    </body>
</html>
