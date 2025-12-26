package org.raa.learning;

/**
 *  Eres un Inspector de hacienda en Andalucía que quiere automatizar cuánto debe pagar en IRPF cada trabajador por cuenta ajena
 *  Los tramos del IRPF según la renta en la comunidad autónoma son los siguientes:
 *
 * Tramo IRPF 2025	        Tipo Estatal	        Tipo Autonómico	    Tipo total
 *  0 € -      12.450 €	        9.50%	            9.50%	            19.00%
 * 12.450 € - 13.000 €	        12.00%	            9.50%	            21.50%
 * 13.000 € - 20.200 €	        12.00%	            12.00%	            24.00%
 * 20.200 € - 21.000 €	        15.00%	            12.00%	            27.00%
 * 21.000 € - 35.200 €	        15.00%	            15.00%	            30.00%
 * 35.200 € - 50.000 €	        18.50%	            18.50%	            37.00%
 * 50.000 € - 60.000 €	        18.50%	            22.50%	            41.00%
 * 60.000 € - 300.000 €	        22.50%	            22.50%	            45.00%
 * 300.000 € - En adelante	    24.50%	            22.50%	            47.00%
 *
 *
 * El ejercio consiste en crear dos funciones
 *
 *  1. double calcularImpuesto(double salario)
 *
 *     En función de la tabla de arriba (VER TIPO AUTONÓMICO) calcular cada tramo que corresponda
 *     al salario introducido. Ejemplo: si el salario es 30000 euros, los primeros 12450 euros se
 *     gravan un 9.5%. de 12450 hasta 13000 otros 9.5%. De 13k a 20,2k un 12%. De 20.2k hasta 21k otro 12%.
 *     de 21k a 35,2k un 15%.
 *
 *     La funcion devuelve el agregado de todos los tramos, es decir, el total que el asalariado pagaría en concepto
 *     de IRPF al año
 *
 *  2. double calcularPagoImpuesto(double salario, double pagado)
 *
 *    Esta función devuelve la diferencia entre lo que el trabajador HA PAGADO y lo que DEBERÍA HABER PAGADO.
 *    Es decir, si sale a devolver o a pagar.
 *
 *    Vamos a considerar A PAGAR si el valor es > 0
 *    Vamos a considerar HA DEVOLVER si el valor es < 0
 *
 *
 *
 *
 * */
public class Ejercicio7 {
}
