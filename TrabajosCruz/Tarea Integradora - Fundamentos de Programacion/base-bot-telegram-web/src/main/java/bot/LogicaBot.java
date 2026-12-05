package bot;

public class LogicaBot {

    private static final int MAX = 30;

    // Estados de la conversacion:
    // 0 = menu principal
    // 1 = pidiendo nombre para agregar
    // 2 = pidiendo precio para agregar
    // 3 = pidiendo existencia para agregar
    // 4 = pidiendo nombre para buscar
    // 5 = pidiendo nombre para vender
    // 6 = pidiendo cantidad a vender
    // 7 = bot pausado (despues de salir)
    private int estado = 0;

    private String[] nombres = new String[MAX];
    private double[] precios = new double[MAX];
    private int[] existencias = new int[MAX];
    private int total = 0;

    private String nombreTemp = "";
    private double precioTemp = 0.0;
    private int indiceVenta = -1;

    public String responder(String mensaje) {
        if (mensaje == null) {
            return "Escribe un mensaje de texto por favor.";
        }

        String texto = mensaje.trim();
        String minuscula = texto.toLowerCase();

        if (minuscula.equals("cancelar")) {
            limpiarDatosTemporales();
            estado = 0;
            return "Operacion cancelada.\n\n" + menuPrincipal();
        }

        if (minuscula.equals("hola") || minuscula.equals("menu")) {
            limpiarDatosTemporales();
            estado = 0;
            return menuPrincipal();
        }

        if (estado == 7) {
            return "Bot en pausa. Escribe \"hola\" cuando quieras volver a usar el menu.";
        }

        if (estado == 0) {
            return opcionMenu(texto);
        } else if (estado == 1) {
            return pedirNombreAgregar(texto);
        } else if (estado == 2) {
            return pedirPrecioAgregar(texto);
        } else if (estado == 3) {
            return pedirExistenciaAgregar(texto);
        } else if (estado == 4) {
            estado = 0;
            return buscarProducto(texto);
        } else if (estado == 5) {
            return pedirNombreVenta(texto);
        } else if (estado == 6) {
            return pedirCantidadVenta(texto);
        }

        estado = 0;
        return menuPrincipal();
    }

    private void limpiarDatosTemporales() {
        nombreTemp = "";
        precioTemp = 0.0;
        indiceVenta = -1;
    }

    private String menuPrincipal() {
        return "=== MENU PRINCIPAL ===\n"
                + "1. Agregar producto\n"
                + "2. Mostrar inventario\n"
                + "3. Buscar producto\n"
                + "4. Vender\n"
                + "5. Reporte\n"
                + "6. Salir\n"
                + "----------------------\n"
                + "Escribe un numero del 1 al 6.\n"
                + "(Escribe \"cancelar\" en cualquier momento para volver al menu)";
    }

    private String opcionMenu(String opcion) {
        switch (opcion) {
            case "1":
                if (total >= MAX) {
                    return "El inventario ya esta lleno (maximo " + MAX + " productos).";
                }
                estado = 1;
                return "Agregar producto (1/3)\nEscribe el nombre del producto:";

            case "2":
                return mostrarInventario();

            case "3":
                if (total == 0) {
                    return "El inventario esta vacio.";
                }
                estado = 4;
                return "Buscar producto\nEscribe el nombre del producto:";

            case "4":
                if (total == 0) {
                    return "El inventario esta vacio. No hay productos para vender.";
                }
                estado = 5;
                return "Vender producto (1/2)\nEscribe el nombre del producto:";

            case "5":
                return reporte();

            case "6":
                limpiarDatosTemporales();
                estado = 7;
                return "Hasta luego. Escribe \"hola\" cuando quieras volver a empezar.";

            default:
                return "Opcion no valida. Escribe un numero del 1 al 6 o \"menu\".";
        }
    }

    private String pedirNombreAgregar(String nombre) {
        if (nombre.isEmpty()) {
            return "El nombre no puede estar vacio. Escribe el nombre del producto:";
        }
        nombreTemp = nombre;
        estado = 2;
        return "Agregar producto (2/3)\nEscribe el precio de " + nombreTemp + " (mayor que 0):";
    }

    private String pedirPrecioAgregar(String texto) {
        try {
            double precio = Double.parseDouble(texto.replace(",", "."));
            if (precio <= 0) {
                return "El precio debe ser mayor que 0. Intentalo de nuevo:";
            }
            precioTemp = precio;
            estado = 3;
            return "Agregar producto (3/3)\nEscribe la existencia inicial (0 o mayor):";
        } catch (NumberFormatException e) {
            return "Precio no valido. Escribe un numero mayor que 0:";
        }
    }

    private String pedirExistenciaAgregar(String texto) {
        try {
            int existencia = Integer.parseInt(texto.trim());
            if (existencia < 0) {
                return "La existencia no puede ser negativa. Intentalo de nuevo:";
            }

            nombres[total] = nombreTemp;
            precios[total] = precioTemp;
            existencias[total] = existencia;
            total++;

            String confirmacion = "Producto agregado:\n"
                    + "Nombre: " + nombreTemp + "\n"
                    + "Precio: $" + String.format("%.2f", precioTemp) + "\n"
                    + "Existencia: " + existencia;

            limpiarDatosTemporales();
            estado = 0;
            return confirmacion + "\n\n" + menuPrincipal();
        } catch (NumberFormatException e) {
            return "Existencia no valida. Escribe un numero entero (0 o mayor):";
        }
    }

    private String mostrarInventario() {
        if (total == 0) {
            return "El inventario esta vacio.";
        }

        String texto = "=== INVENTARIO ===\n";
        for (int i = 0; i < total; i++) {
            texto = texto + (i + 1) + ". " + nombres[i]
                    + " - Precio: $" + String.format("%.2f", precios[i])
                    + " - Existencia: " + existencias[i] + "\n";
        }
        return texto.trim();
    }

    private int buscarIndice(String nombreBuscado) {
        String buscado = nombreBuscado.trim().toLowerCase();
        for (int i = 0; i < total; i++) {
            if (nombres[i].toLowerCase().equals(buscado)) {
                return i;
            }
        }
        return -1;
    }

    private String buscarProducto(String nombreBuscado) {
        int pos = buscarIndice(nombreBuscado);
        if (pos == -1) {
            return "El producto \"" + nombreBuscado + "\" no esta registrado.";
        }

        return "Producto encontrado:\n"
                + "Nombre: " + nombres[pos] + "\n"
                + "Precio: $" + String.format("%.2f", precios[pos]) + "\n"
                + "Existencia: " + existencias[pos];
    }

    private String pedirNombreVenta(String nombreBuscado) {
        int pos = buscarIndice(nombreBuscado);
        if (pos == -1) {
            estado = 0;
            return "Ese producto no esta registrado. Regresamos al menu.";
        }

        indiceVenta = pos;
        estado = 6;
        return "Vender producto (2/2)\n¿Cuantas piezas de " + nombres[pos] + " se van a vender?";
    }

    private String pedirCantidadVenta(String texto) {
        try {
            int cantidad = Integer.parseInt(texto.trim());
            if (cantidad <= 0) {
                return "La cantidad a vender debe ser mayor que 0. Intentalo de nuevo:";
            }

            int disponibles = existencias[indiceVenta];
            String nombreProd = nombres[indiceVenta];

            if (cantidad > disponibles) {
                limpiarDatosTemporales();
                estado = 0;
                return "Solo quedan " + disponibles + " piezas de " + nombreProd + ". No se realizo la venta.";
            }

            existencias[indiceVenta] = disponibles - cantidad;
            int restantes = existencias[indiceVenta];

            limpiarDatosTemporales();
            estado = 0;

            return "Venta realizada. Quedan " + restantes + " piezas de " + nombreProd + ".";
        } catch (NumberFormatException e) {
            return "Cantidad no valida. Escribe un numero entero mayor que 0:";
        }
    }

    private String reporte() {
        if (total == 0) {
            return "El inventario esta vacio. Valor total: $0.00";
        }

        double valorTotal = 0.0;
        double precioMasCaro = precios[0];
        String productoMasCaro = nombres[0];

        for (int i = 0; i < total; i++) {
            valorTotal = valorTotal + (precios[i] * existencias[i]);
            if (precios[i] > precioMasCaro) {
                precioMasCaro = precios[i];
                productoMasCaro = nombres[i];
            }
        }

        return "=== REPORTE ===\n"
                + "Valor total del inventario: $" + String.format("%.2f", valorTotal) + "\n"
                + "Producto mas caro: " + productoMasCaro + " ($" + String.format("%.2f", precioMasCaro) + ")";
    }
}