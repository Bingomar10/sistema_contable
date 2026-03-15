<%@page import="ModeloDao.DaoCiclo"%>
<header class="my-header">
    <div class="texto" >
        <span><b>Sistema de Ciclos Contables SIC-2022</b></span>
    </div>
    <div class="my-div-right "  >
        <div class="navbar-collapse navbar-collapse-toolbar collapse"  id="barra-menu">



            <!--<a class="dropdown-toggle" data-toggle="dropdown" href="#" aria-expanded="false">
                <i class="fa fa-user fa-fw "></i> <i class="fa fa-caret-down"></i>
            </a>
            <ul class="dropdown-menu dropdown-user">

                <li><a href="editSesion.do?id_codigo=<%%>"><i class="fa fa-gear fa-fw"></i> Configuración</a>
                </li>
                <li class="divider"></li>
                <li><a  href="#" data-toggle="modal" data-target="#myModal"><i class="fa fa-sign-out fa-fw" ></i> Cerrar Sesión</a>
                </li>
            </ul>-->
        </div>
    </div>

</header>
<div class="modal fade" id="myModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                <h4 class="modal-title" id="myModalLabel">Sesión</h4>
            </div>
            <div class="modal-body">
                <center>
                    <i class="fas fa-running fa-4x"></i>
                    <br/>
                    Desea finalizar sesión ? 
                </center>
            </div>

            <div class="modal-footer">
                <button type="button" class="btn btn-danger" data-dismiss="modal">No</button>
                <a href="Login.jsp"><button type="button" class="btn btn-success" >Sí</button></a>
            </div>
        </div>
    </div>
</div>

<div class="page-wrapper chiller-theme toggled">

    <nav id="sidebar" class="sidebar-wrapper">
        <div class="sidebar-content">
            <div class="sidebar-header">
                <div class="user-pic">
                    <img class="img-responsive img-rounded" src="resources/dist/logo.png"
                         alt="User picture">
                </div>
            </div>
            <!-- sidebar-header  -->
            <div class="sidebar-menu">
                <ul>
                    <li class="header-menu">
                        <span>Menú</span>
                    </li>
                    <li class="sidebar-dropdown">
                        <a href="index.jsp">
                            <i class="glyphicon glyphicon-th-large"></i>
                            <span>Escritorio</span>
                        </a>
                    </li>
                    <li class="header-menu">
                        <span>Registros</span>
                    </li>
                    <%
                        DaoCiclo m=new DaoCiclo();
                        if(m.ListaCiclos().size()>0){
                    %>
                    
                    <li class="sidebar-dropdown">
                        <a href="#">
                            <i class="glyphicon glyphicon-stats"></i>
                            <span>Cuentas</span>
                        </a>
                        <div class="sidebar-submenu">
                            <ul>

                                <li>
                                    <a href="NuevaCuenta.jsp">Nuevo Registro</a>
                                </li>
                                <li>
                                    <a href="CatalogoCuentas.jsp">Catalogo</a>
                                </li>
                            </ul>
                        </div>
                    </li> 
                    <li class="sidebar-dropdown">
                        <a href="#">
                            <i class="fa  fa-file-text-o"></i>
                            <span>Libro Diario</span>
                        </a>
                        <div class="sidebar-submenu">
                            <ul>
                                <li>
                                    <a href="mostrarTransaccion.do">Nueva Transaccion</a>
                                </li>
                                <li>
                                    <a href="PartidasDiarias.jsp">Partidas</a>
                                </li>
                            </ul>
                        </div>
                    </li>
                    <li class="sidebar-dropdown">
                        <a href="LibroMayor.jsp">
                            <i class="fa fa-book"></i>
                            <span>Libro Mayor</span>
                        </a>
                     </li>
                      <li class="sidebar-dropdown">
                        <a href="Balanza.jsp">
                            <i class="fa fa-bar-chart"></i>
                            <span>Balanza</span>
                        </a>
                     </li>
                    
                    
                    <%}%>
                    
                    
                    <li class="sidebar-dropdown">
                        <a href="VistaCierre.jsp">
                            <i class="glyphicon glyphicon-lock"></i>
                            <span>Cierre Contable</span>
                        </a>
                    </li>
                      <li class="sidebar-dropdown">
                        <a href="Apertura.jsp">
                            <i class="glyphicon glyphicon-list-alt"></i>
                            <span>Ciclos Contables</span>
                        </a>
                     </li>
                    


                    
                    <%--
                    <li class="header-menu">
                        <span>Informes</span>
                    </li>
                    <li class="sidebar-dropdown">
                        <a href="#">
                            <i class="fa fa-files-o"></i>
                            <span>Reportes</span>
                        </a>
                        <div class="sidebar-submenu">
                            <ul>
                                <li>
                                    <a href="">Reportes de Usuarios</a>
                                </li>
                            </ul>
                        </div>
                    </li>
                    

                    <li class="sidebar-dropdown">
                        <a href="#">
                            <i class="fa fa-info"></i>
                            <span>Consultas</span>
                        </a>
                        <div class="sidebar-submenu">
                            <ul>
                                <li>
                                    <a href=""> Ver Consultas</a>
                                </li>
                            </ul>
                        </div>
                    </li>
                    
                    <li class="sidebar-dropdown">
                        <a href="#">
                            <i class="fa fa-database"></i>
                            <span>Back Up</span>
                        </a>
                        <div class="sidebar-submenu">
                            <ul>
                                <li>
                                    <a href="">Crear Respaldo</a>
                                </li>
                            </ul>
                        </div>
                    </li>
                    <li class="sidebar-dropdown">
                        <a href="#">
                            <i class="fa fa-question-circle"></i>
                            <span>Ayuda</span>
                        </a>
                        <div class="sidebar-submenu">
                            <ul>
                                <li>
                                    <a href="" type="aplication/pdf" target="target">Manual de Usuario</a>
                                </li>
                            </ul>
                        </div>
                    </li>--%>
                    <li class="header-menu">
                        <span>Información</span>
                    </li>
                    <li class="sidebar-dropdown">
                        <a href="AcercaDe.jsp">
                            <i class="glyphicon glyphicon-tag"></i>
                            <span>Acerca de</span>
                        </a>
                    </li>

                </ul>
            </div>
            <!-- sidebar-menu  -->
        </div>
        <!-- sidebar-content  -->
    </nav>
    <!-- sidebar-wrapper  -->


