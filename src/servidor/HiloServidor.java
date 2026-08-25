package servidor;

import conexion.ConexionBD;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JTextArea;
import modelo.Cliente;
import modelo.Producto;
import modelo.Usuario;
import java.sql.Statement;
import modelo.DetalleFactura;
import modelo.Factura;


public class HiloServidor extends Thread {

    private int puerto;
    private JTextArea txtServidor;

    public HiloServidor(
            int puerto,
            JTextArea txtServidor) {

        this.puerto = puerto;
        this.txtServidor = txtServidor;
    }

    @Override
    public void run() {

        try {

            ServerSocket servidor =
                    new ServerSocket(puerto);

            txtServidor.append(
                    "Servidor iniciado\n"
            );

            while (true) {

                Socket socketCliente =
                        servidor.accept();

                txtServidor.append(
                        "Nueva conexion recibida\n"
                );

                atenderCliente(socketCliente);
            }

        } catch (IOException ex) {

            txtServidor.append(
                    "Error en el servidor: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void atenderCliente(
            Socket socketCliente) {

        try {

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socketCliente.getInputStream()
                    );

            String operacion =
                    (String) entrada.readObject();

            switch (operacion) {

                case "REGISTRAR_CLIENTE":
                    registrarCliente(entrada);
                    break;

                case "CONSULTAR_CLIENTES":
                    consultarClientes(socketCliente);
                    break;

                case "MODIFICAR_CLIENTE":
                    modificarCliente(entrada);
                    break;

                case "ELIMINAR_CLIENTE":
                    eliminarCliente(entrada);
                    break;
                    
                case "REGISTRAR_PRODUCTO":
                    registrarProducto(entrada);
                    break;

                case "CONSULTAR_PRODUCTOS":
                    consultarProductos(socketCliente);
                    break;

                case "MODIFICAR_PRODUCTO":
                    modificarProducto(entrada);
                    break;

                case "ELIMINAR_PRODUCTO":
                    eliminarProducto(entrada);
                    break;
                    
                case "REGISTRAR_USUARIO":
                    registrarUsuario(entrada);
                    break;

                case "CONSULTAR_USUARIOS":
                    consultarUsuarios(socketCliente);
                    break;

                case "MODIFICAR_USUARIO":
                    modificarUsuario(entrada);
                    break;

                case "ELIMINAR_USUARIO":
                    eliminarUsuario(entrada);
                    break;
                    
                case "INICIAR_SESION":
                    iniciarSesion(
                            entrada,
                            socketCliente
                    );
                    break;
                    
                case "GENERAR_FACTURA":
                    generarFactura(
                            entrada,
                            socketCliente
                    );
                    break;
                    
                case "CONSULTAR_REPORTE":
                    consultarReporte(socketCliente);
                    break;
                    
                case "CONSULTAR_RESUMEN":
                    consultarResumen(
                            socketCliente
                    );
                    break;

                default:

                    txtServidor.append(
                            "Operacion no reconocida: "
                            + operacion
                            + "\n"
                    );

                    break;
                    
            }

            entrada.close();
            socketCliente.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            txtServidor.append(
                    "Error al procesar cliente: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void registrarCliente(
            ObjectInputStream entrada) {

        String sql =
                "INSERT INTO CLIENTES "
                + "(NOMBRE, TELEFONO, CORREO, DIRECCION) "
                + "VALUES (?, ?, ?, ?)";

        try {

            Cliente cliente =
                    (Cliente) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setString(
                    1,
                    cliente.getNombre()
            );

            sentencia.setString(
                    2,
                    cliente.getTelefono()
            );

            sentencia.setString(
                    3,
                    cliente.getCorreo()
            );

            sentencia.setString(
                    4,
                    cliente.getDireccion()
            );

            sentencia.executeUpdate();

            txtServidor.append(
                    "Cliente registrado: "
                    + cliente.getNombre()
                    + "\n"
            );

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al registrar cliente: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void consultarClientes(
            Socket socketCliente) {

        ArrayList<Cliente> listaClientes =
                new ArrayList<>();

        String sql =
                "SELECT IDCLIENTE, NOMBRE, "
                + "TELEFONO, CORREO, DIRECCION "
                + "FROM CLIENTES "
                + "ORDER BY IDCLIENTE";

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            ResultSet resultado =
                    sentencia.executeQuery();

            while (resultado.next()) {

                Cliente cliente =
                        new Cliente(
                                resultado.getInt(
                                        "IDCLIENTE"
                                ),
                                resultado.getString(
                                        "NOMBRE"
                                ),
                                resultado.getString(
                                        "TELEFONO"
                                ),
                                resultado.getString(
                                        "CORREO"
                                ),
                                resultado.getString(
                                        "DIRECCION"
                                )
                        );

                listaClientes.add(cliente);
            }

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socketCliente.getOutputStream()
                    );

            salida.writeObject(listaClientes);
            salida.flush();

            resultado.close();
            sentencia.close();
            conexion.close();

            txtServidor.append(
                    "Consulta de clientes realizada\n"
            );

        } catch (IOException
                | SQLException ex) {

            txtServidor.append(
                    "Error al consultar clientes: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void modificarCliente(
            ObjectInputStream entrada) {

        String sql =
                "UPDATE CLIENTES "
                + "SET NOMBRE = ?, "
                + "TELEFONO = ?, "
                + "CORREO = ?, "
                + "DIRECCION = ? "
                + "WHERE IDCLIENTE = ?";

        try {

            Cliente cliente =
                    (Cliente) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setString(
                    1,
                    cliente.getNombre()
            );

            sentencia.setString(
                    2,
                    cliente.getTelefono()
            );

            sentencia.setString(
                    3,
                    cliente.getCorreo()
            );

            sentencia.setString(
                    4,
                    cliente.getDireccion()
            );

            sentencia.setInt(
                    5,
                    cliente.getIdCliente()
            );

            int filas =
                    sentencia.executeUpdate();

            if (filas > 0) {

                txtServidor.append(
                        "Cliente modificado: "
                        + cliente.getNombre()
                        + "\n"
                );

            } else {

                txtServidor.append(
                        "Cliente no encontrado\n"
                );
            }

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al modificar cliente: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void eliminarCliente(
            ObjectInputStream entrada) {

        String sql =
                "DELETE FROM CLIENTES "
                + "WHERE IDCLIENTE = ?";

        try {

            Cliente cliente =
                    (Cliente) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setInt(
                    1,
                    cliente.getIdCliente()
            );

            int filas =
                    sentencia.executeUpdate();

            if (filas > 0) {

                txtServidor.append(
                        "Cliente eliminado. ID: "
                        + cliente.getIdCliente()
                        + "\n"
                );

            } else {

                txtServidor.append(
                        "Cliente no encontrado\n"
                );
            }

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al eliminar cliente: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }
    private void registrarProducto(
            
        ObjectInputStream entrada) {

    String sql =
            "INSERT INTO PRODUCTOS "
            + "(NOMBRE, CATEGORIA, PRECIO, CANTIDAD) "
            + "VALUES (?, ?, ?, ?)";

    try {

        Producto producto =
                (Producto) entrada.readObject();

        Connection conexion =
                ConexionBD.conectar();

        PreparedStatement sentencia =
                conexion.prepareStatement(sql);

        sentencia.setString(
                1,
                producto.getNombre()
        );

        sentencia.setString(
                2,
                producto.getCategoria()
        );

        sentencia.setDouble(
                3,
                producto.getPrecio()
        );

        sentencia.setInt(
                4,
                producto.getCantidadStock()
        );

        sentencia.executeUpdate();

        txtServidor.append(
                "Producto registrado: "
                + producto.getNombre()
                + "\n"
        );

        sentencia.close();
        conexion.close();

    } catch (IOException
            | ClassNotFoundException
            | SQLException ex) {

        txtServidor.append(
                "Error al registrar producto: "
                + ex.getMessage()
                + "\n"
        );
    }
    }

    private void consultarProductos(
            Socket socketCliente) {

        ArrayList<Producto> listaProductos =
                new ArrayList<>();

        String sql =
                "SELECT CODIGO, NOMBRE, CATEGORIA, "
                + "PRECIO, CANTIDAD "
                + "FROM PRODUCTOS "
                + "ORDER BY CODIGO";

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            ResultSet resultado =
                    sentencia.executeQuery();

            while (resultado.next()) {

                Producto producto =
                        new Producto(
                                resultado.getInt(
                                        "CODIGO"
                                ),
                                resultado.getString(
                                        "NOMBRE"
                                ),
                                resultado.getString(
                                        "CATEGORIA"
                                ),
                                resultado.getDouble(
                                        "PRECIO"
                                ),
                                resultado.getInt(
                                        "CANTIDAD"
                                )
                        );

                listaProductos.add(
                        producto
                );
            }

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socketCliente.getOutputStream()
                    );

            salida.writeObject(
                    listaProductos
            );

            salida.flush();

            resultado.close();
            sentencia.close();
            conexion.close();

            txtServidor.append(
                    "Consulta de productos realizada\n"
            );

        } catch (IOException
                | SQLException ex) {

            txtServidor.append(
                    "Error al consultar productos: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void modificarProducto(
            ObjectInputStream entrada) {

        String sql =
                "UPDATE PRODUCTOS "
                + "SET NOMBRE = ?, "
                + "CATEGORIA = ?, "
                + "PRECIO = ?, "
                + "CANTIDAD = ? "
                + "WHERE CODIGO = ?";

        try {

            Producto producto =
                    (Producto) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setString(
                    1,
                    producto.getNombre()
            );

            sentencia.setString(
                    2,
                    producto.getCategoria()
            );

            sentencia.setDouble(
                    3,
                    producto.getPrecio()
            );

            sentencia.setInt(
                    4,
                    producto.getCantidadStock()
            );

            sentencia.setInt(
                    5,
                    producto.getIdProducto()
            );

            int filas =
                    sentencia.executeUpdate();

            if (filas > 0) {

                txtServidor.append(
                        "Producto modificado: "
                        + producto.getNombre()
                        + "\n"
                );

            } else {

                txtServidor.append(
                        "Producto no encontrado\n"
                );
            }

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al modificar producto: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void eliminarProducto(
            ObjectInputStream entrada) {

        String sql =
                "DELETE FROM PRODUCTOS "
                + "WHERE CODIGO = ?";

        try {

            Producto producto =
                    (Producto) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setInt(
                    1,
                    producto.getIdProducto()
            );

            int filas =
                    sentencia.executeUpdate();

            if (filas > 0) {

                txtServidor.append(
                        "Producto eliminado. Código: "
                        + producto.getIdProducto()
                        + "\n"
                );

            } else {

                txtServidor.append(
                        "Producto no encontrado\n"
                );
            }

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al eliminar producto: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }
    
    private void registrarUsuario(
            ObjectInputStream entrada) {

        String sql =
                "INSERT INTO USUARIOS "
                + "(NOMBREUSUARIO, CONTRASENA, ROL) "
                + "VALUES (?, ?, ?)";

        try {

            Usuario usuario =
                    (Usuario) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setString(
                    1,
                    usuario.getNombreUsuario()
            );

            sentencia.setString(
                    2,
                    usuario.getContrasena()
            );

            sentencia.setString(
                    3,
                    usuario.getRol()
            );

            sentencia.executeUpdate();

            txtServidor.append(
                    "Usuario registrado: "
                    + usuario.getNombreUsuario()
                    + "\n"
            );

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al registrar usuario: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void consultarUsuarios(
            Socket socketCliente) {

        ArrayList<Usuario> listaUsuarios =
                new ArrayList<>();

        String sql =
                "SELECT IDUSUARIO, NOMBREUSUARIO, "
                + "CONTRASENA, ROL "
                + "FROM USUARIOS "
                + "ORDER BY IDUSUARIO";

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            ResultSet resultado =
                    sentencia.executeQuery();

            while (resultado.next()) {

                Usuario usuario =
                        new Usuario(
                                resultado.getInt(
                                        "IDUSUARIO"
                                ),
                                resultado.getString(
                                        "NOMBREUSUARIO"
                                ),
                                resultado.getString(
                                        "CONTRASENA"
                                ),
                                resultado.getString(
                                        "ROL"
                                )
                        );

                listaUsuarios.add(usuario);
            }

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socketCliente.getOutputStream()
                    );

            salida.writeObject(listaUsuarios);
            salida.flush();

            resultado.close();
            sentencia.close();
            conexion.close();

            txtServidor.append(
                    "Consulta de usuarios realizada\n"
            );

        } catch (IOException
                | SQLException ex) {

            txtServidor.append(
                    "Error al consultar usuarios: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void modificarUsuario(
            ObjectInputStream entrada) {

        String sql =
                "UPDATE USUARIOS "
                + "SET NOMBREUSUARIO = ?, "
                + "CONTRASENA = ?, "
                + "ROL = ? "
                + "WHERE IDUSUARIO = ?";

        try {

            Usuario usuario =
                    (Usuario) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setString(
                    1,
                    usuario.getNombreUsuario()
            );

            sentencia.setString(
                    2,
                    usuario.getContrasena()
            );

            sentencia.setString(
                    3,
                    usuario.getRol()
            );

            sentencia.setInt(
                    4,
                    usuario.getIdUsuario()
            );

            int filas =
                    sentencia.executeUpdate();

            if (filas > 0) {

                txtServidor.append(
                        "Usuario modificado: "
                        + usuario.getNombreUsuario()
                        + "\n"
                );

            } else {

                txtServidor.append(
                        "Usuario no encontrado\n"
                );
            }

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al modificar usuario: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }

    private void eliminarUsuario(
            ObjectInputStream entrada) {

        String sql =
                "DELETE FROM USUARIOS "
                + "WHERE IDUSUARIO = ?";

        try {

            Usuario usuario =
                    (Usuario) entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setInt(
                    1,
                    usuario.getIdUsuario()
            );

            int filas =
                    sentencia.executeUpdate();

            if (filas > 0) {

                txtServidor.append(
                        "Usuario eliminado. ID: "
                        + usuario.getIdUsuario()
                        + "\n"
                );

            } else {

                txtServidor.append(
                        "Usuario no encontrado\n"
                );
            }

            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al eliminar usuario: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }
    
    private void iniciarSesion(
            ObjectInputStream entrada,
            Socket socketCliente) {

        String sql =
                "SELECT IDUSUARIO, "
                + "NOMBREUSUARIO, "
                + "CONTRASENA, "
                + "ROL "
                + "FROM USUARIOS "
                + "WHERE NOMBREUSUARIO = ? "
                + "AND CONTRASENA = ?";

        try {

            String nombreUsuario =
                    (String)
                    entrada.readObject();

            String contrasena =
                    (String)
                    entrada.readObject();

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setString(
                    1,
                    nombreUsuario
            );

            sentencia.setString(
                    2,
                    contrasena
            );

            ResultSet resultado =
                    sentencia.executeQuery();

            Usuario usuario =
                    null;

            if (resultado.next()) {

                usuario =
                        new Usuario(
                                resultado.getInt(
                                        "IDUSUARIO"
                                ),
                                resultado.getString(
                                        "NOMBREUSUARIO"
                                ),
                                resultado.getString(
                                        "CONTRASENA"
                                ),
                                resultado.getString(
                                        "ROL"
                                )
                        );

                txtServidor.append(
                        "Inicio de sesión correcto: "
                        + usuario.getNombreUsuario()
                        + "\n"
                );

            } else {

                txtServidor.append(
                        "Intento de inicio de sesión fallido\n"
                );
            }

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socketCliente
                                    .getOutputStream()
                    );

            /*
             * Si las credenciales son correctas
             * enviamos el Usuario.
             *
             * Si no, enviamos null.
             */
            salida.writeObject(
                    usuario
            );

            salida.flush();

            resultado.close();
            sentencia.close();
            conexion.close();

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            txtServidor.append(
                    "Error al iniciar sesión: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }
    
    private void generarFactura(
            ObjectInputStream entrada,
            Socket socketCliente) {

        Connection conexion = null;

        int numeroFactura = -1;

        try {

            Factura factura =
                    (Factura)
                    entrada.readObject();

            conexion =
                    ConexionBD.conectar();

            /*
             * IMPORTANTE:
             * Toda la factura será una sola transacción.
             */
            conexion.setAutoCommit(false);

            /*
             * VALIDAR STOCK ANTES DE GUARDAR.
             */
            for (DetalleFactura detalle
                    : factura.getDetalles()) {

                String sqlStock =
                        "SELECT CANTIDAD "
                        + "FROM PRODUCTOS "
                        + "WHERE CODIGO = ?";

                PreparedStatement sentenciaStock =
                        conexion.prepareStatement(
                                sqlStock
                        );

                sentenciaStock.setInt(
                        1,
                        detalle.getCodigoProducto()
                );

                ResultSet resultadoStock =
                        sentenciaStock.executeQuery();

                if (!resultadoStock.next()) {

                    throw new SQLException(
                            "Producto no encontrado."
                    );
                }

                int stockActual =
                        resultadoStock.getInt(
                                "CANTIDAD"
                        );

                if (stockActual
                        < detalle.getCantidad()) {

                    throw new SQLException(
                            "Stock insuficiente para "
                            + detalle.getNombreProducto()
                    );
                }

                resultadoStock.close();
                sentenciaStock.close();
            }

            /*
             * INSERTAR FACTURA
             */
            String sqlFactura =
                    "INSERT INTO FACTURAS "
                    + "(FECHA, IDCLIENTE, SUBTOTAL, IMPUESTO, TOTAL) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement sentenciaFactura =
                    conexion.prepareStatement(
                            sqlFactura,
                            Statement.RETURN_GENERATED_KEYS
                    );

            sentenciaFactura.setDate(
                    1,
                    factura.getFecha()
            );

            sentenciaFactura.setInt(
                    2,
                    factura.getIdCliente()
            );

            sentenciaFactura.setDouble(
                    3,
                    factura.getSubtotal()
            );

            sentenciaFactura.setDouble(
                    4,
                    factura.getImpuesto()
            );

            sentenciaFactura.setDouble(
                    5,
                    factura.getTotal()
            );

            sentenciaFactura.executeUpdate();

            ResultSet claves =
                    sentenciaFactura
                            .getGeneratedKeys();

            if (claves.next()) {

                numeroFactura =
                        claves.getInt(1);
            }

            claves.close();
            sentenciaFactura.close();

            if (numeroFactura <= 0) {

                throw new SQLException(
                        "No fue posible obtener "
                        + "el número de factura."
                );
            }

            /*
             * GUARDAR DETALLES
             */
            String sqlDetalle =
                    "INSERT INTO DETALLEFACTURA "
                    + "(NUMEROFACTURA, CODIGO, "
                    + "CANTIDAD, PRECIOUNITARIO, SUBTOTAL) "
                    + "VALUES (?, ?, ?, ?, ?)";

            /*
             * DESCONTAR INVENTARIO
             */
            String sqlInventario =
                    "UPDATE PRODUCTOS "
                    + "SET CANTIDAD = CANTIDAD - ? "
                    + "WHERE CODIGO = ?";

            for (DetalleFactura detalle
                    : factura.getDetalles()) {

                PreparedStatement sentenciaDetalle =
                        conexion.prepareStatement(
                                sqlDetalle
                        );

                sentenciaDetalle.setInt(
                        1,
                        numeroFactura
                );

                sentenciaDetalle.setInt(
                        2,
                        detalle.getCodigoProducto()
                );

                sentenciaDetalle.setInt(
                        3,
                        detalle.getCantidad()
                );

                sentenciaDetalle.setDouble(
                        4,
                        detalle.getPrecioUnitario()
                );

                sentenciaDetalle.setDouble(
                        5,
                        detalle.getSubtotal()
                );

                sentenciaDetalle.executeUpdate();
                sentenciaDetalle.close();

                PreparedStatement sentenciaInventario =
                        conexion.prepareStatement(
                                sqlInventario
                        );

                sentenciaInventario.setInt(
                        1,
                        detalle.getCantidad()
                );

                sentenciaInventario.setInt(
                        2,
                        detalle.getCodigoProducto()
                );

                sentenciaInventario.executeUpdate();
                sentenciaInventario.close();
            }

            /*
             * CONFIRMAR TODA LA TRANSACCIÓN.
             */
            conexion.commit();

            txtServidor.append(
                    "Factura generada. Número: "
                    + numeroFactura
                    + "\n"
            );

        } catch (IOException
                | ClassNotFoundException
                | SQLException ex) {

            if (conexion != null) {

                try {

                    conexion.rollback();

                } catch (SQLException error) {

                    txtServidor.append(
                            "Error al revertir factura: "
                            + error.getMessage()
                            + "\n"
                    );
                }
            }

            numeroFactura = -1;

            txtServidor.append(
                    "Error al generar factura: "
                    + ex.getMessage()
                    + "\n"
            );

        } finally {

            /*
             * EL SERVIDOR SIEMPRE RESPONDE.
             */
            try {

                ObjectOutputStream salida =
                        new ObjectOutputStream(
                                socketCliente
                                        .getOutputStream()
                        );

                salida.writeObject(
                        numeroFactura
                );

                salida.flush();

            } catch (IOException ex) {

                txtServidor.append(
                        "Error al responder factura: "
                        + ex.getMessage()
                        + "\n"
                );
            }

            if (conexion != null) {

                try {

                    conexion.close();

                } catch (SQLException ex) {

                    System.out.println(
                            ex.getMessage()
                    );
                }
            }
        }
    }
    
    private void consultarReporte(
            Socket socketCliente) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            /*
             * TOTAL CLIENTES
             */
            String sqlClientes =
                    "SELECT COUNT(*) AS TOTAL "
                    + "FROM CLIENTES";

            PreparedStatement sentenciaClientes =
                    conexion.prepareStatement(
                            sqlClientes
                    );

            ResultSet resultadoClientes =
                    sentenciaClientes.executeQuery();

            int cantidadClientes = 0;

            if (resultadoClientes.next()) {

                cantidadClientes =
                        resultadoClientes.getInt(
                                "TOTAL"
                        );
            }

            resultadoClientes.close();
            sentenciaClientes.close();

            /*
             * TOTAL PRODUCTOS
             */
            String sqlProductos =
                    "SELECT COUNT(*) AS TOTAL "
                    + "FROM PRODUCTOS";

            PreparedStatement sentenciaProductos =
                    conexion.prepareStatement(
                            sqlProductos
                    );

            ResultSet resultadoProductos =
                    sentenciaProductos.executeQuery();

            int cantidadProductos = 0;

            if (resultadoProductos.next()) {

                cantidadProductos =
                        resultadoProductos.getInt(
                                "TOTAL"
                        );
            }

            resultadoProductos.close();
            sentenciaProductos.close();

            /*
             * TOTAL FACTURAS E INGRESOS
             */
            String sqlResumen =
                    "SELECT COUNT(*) AS CANTIDAD, "
                    + "COALESCE(SUM(TOTAL), 0) AS INGRESOS "
                    + "FROM FACTURAS";

            PreparedStatement sentenciaResumen =
                    conexion.prepareStatement(
                            sqlResumen
                    );

            ResultSet resultadoResumen =
                    sentenciaResumen.executeQuery();

            int cantidadFacturas = 0;
            double ingresos = 0;

            if (resultadoResumen.next()) {

                cantidadFacturas =
                        resultadoResumen.getInt(
                                "CANTIDAD"
                        );

                ingresos =
                        resultadoResumen.getDouble(
                                "INGRESOS"
                        );
            }

            resultadoResumen.close();
            sentenciaResumen.close();

            /*
             * HISTORIAL DE FACTURAS
             */
            ArrayList<Factura> listaFacturas =
                    new ArrayList<>();

            String sqlFacturas =
                    "SELECT F.NUMEROFACTURA, "
                    + "F.FECHA, "
                    + "F.IDCLIENTE, "
                    + "C.NOMBRE, "
                    + "F.SUBTOTAL, "
                    + "F.IMPUESTO, "
                    + "F.TOTAL "
                    + "FROM FACTURAS F "
                    + "INNER JOIN CLIENTES C "
                    + "ON F.IDCLIENTE = C.IDCLIENTE "
                    + "ORDER BY F.NUMEROFACTURA DESC";

            PreparedStatement sentenciaFacturas =
                    conexion.prepareStatement(
                            sqlFacturas
                    );

            ResultSet resultadoFacturas =
                    sentenciaFacturas.executeQuery();

            while (resultadoFacturas.next()) {

                Factura factura =
                        new Factura(
                                resultadoFacturas.getInt(
                                        "NUMEROFACTURA"
                                ),
                                resultadoFacturas.getDate(
                                        "FECHA"
                                ),
                                resultadoFacturas.getInt(
                                        "IDCLIENTE"
                                ),
                                resultadoFacturas.getString(
                                        "NOMBRE"
                                )
                        );

                factura.setSubtotal(
                        resultadoFacturas.getDouble(
                                "SUBTOTAL"
                        )
                );

                factura.setImpuesto(
                        resultadoFacturas.getDouble(
                                "IMPUESTO"
                        )
                );

                factura.setTotal(
                        resultadoFacturas.getDouble(
                                "TOTAL"
                        )
                );

                listaFacturas.add(
                        factura
                );
            }

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socketCliente.getOutputStream()
                    );

            salida.writeObject(
                    cantidadClientes
            );

            salida.writeObject(
                    cantidadProductos
            );

            salida.writeObject(
                    cantidadFacturas
            );

            salida.writeObject(
                    ingresos
            );

            salida.writeObject(
                    listaFacturas
            );

            salida.flush();

            resultadoFacturas.close();
            sentenciaFacturas.close();
            conexion.close();

            txtServidor.append(
                    "Reporte de ventas consultado\n"
            );

        } catch (IOException
                | SQLException ex) {

            txtServidor.append(
                    "Error al consultar reporte: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }
    
    private void consultarResumen(
            Socket socketCliente) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            /*
             * CLIENTES
             */
            int cantidadClientes =
                    contarRegistros(
                            conexion,
                            "CLIENTES"
                    );

            /*
             * USUARIOS
             */
            int cantidadUsuarios =
                    contarRegistros(
                            conexion,
                            "USUARIOS"
                    );

            /*
             * PRODUCTOS
             */
            int cantidadProductos =
                    contarRegistros(
                            conexion,
                            "PRODUCTOS"
                    );

            /*
             * FACTURAS
             */
            int cantidadFacturas =
                    contarRegistros(
                            conexion,
                            "FACTURAS"
                    );

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socketCliente
                                    .getOutputStream()
                    );

            salida.writeObject(
                    cantidadClientes
            );

            salida.writeObject(
                    cantidadUsuarios
            );

            salida.writeObject(
                    cantidadProductos
            );

            salida.writeObject(
                    cantidadFacturas
            );

            salida.flush();

            conexion.close();

            txtServidor.append(
                    "Resumen general consultado\n"
            );

        } catch (IOException
                | SQLException ex) {

            txtServidor.append(
                    "Error al consultar resumen: "
                    + ex.getMessage()
                    + "\n"
            );
        }
    }
    
    private int contarRegistros(
            Connection conexion,
            String tabla)
            throws SQLException {

        String sql =
                "SELECT COUNT(*) AS TOTAL FROM "
                + tabla;

        PreparedStatement sentencia =
                conexion.prepareStatement(
                        sql
                );

        ResultSet resultado =
                sentencia.executeQuery();

        int total = 0;

        if (resultado.next()) {

            total =
                    resultado.getInt(
                            "TOTAL"
                    );
        }

        resultado.close();
        sentencia.close();

        return total;
    }
    
}