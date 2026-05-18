/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentas;

/**
 * Clase que representa una cuenta bancaria.
 *
 * @author Priscila Torres Perdomo
 * @version 1.0
 * @since 2026
 * @see <a href="https://docs.oracle.com/en/java/">Java Documentation</a>
 */
public class CCuenta {

    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInterés;

    public CCuenta() {
    }

    /**
     * Constructor con parámetros.
     *
     * @param nom nombre del titular
     * @param cue número de cuenta
     * @param sal saldo inicial
     * @param tipo tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInterés = tipo;
    }

    /**
     * Devuelve el saldo actual.
     *
     * @return saldo actual
     */
    public double estado() {
        return saldo;
    }

    /**
     * Retira dinero de la cuenta.
     *
     * @param cantidad cantidad a retirar
     */
    public void retirar(double cantidad) {

        try {

            System.out.println("Retiro en cuenta: " + cantidad);

            if (cantidad <= 0) {
                throw new Exception("No se puede retirar una cantidad negativa");
            }

            if (estado() < cantidad) {
                throw new Exception("No hay suficiente saldo");
            }

            saldo = saldo - cantidad;

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    /**
     * Ingresa dinero en la cuenta.
     *
     * @param cantidad cantidad a ingresar
     */
    public void ingresar(double cantidad) {

        try {

            System.out.println("Ingreso en cuenta: " + cantidad);

            if (cantidad < 0) {
                throw new Exception("No se puede ingresar una cantidad negativa");
            }

            saldo = saldo + cantidad;

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTipoInterés() {
        return tipoInterés;
    }

    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
}