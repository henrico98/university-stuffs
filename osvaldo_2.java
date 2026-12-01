
// WARNING! This code was wrriten in portugues, reason, because i made it exclusively for my university!

//-------------------------------------------------------//
//  made by...: Henrico Avila                            *
//  date......: 12/01/2026                               *
//  proposal..: Find an approximation for average        *
//              velocity(V(x)) and acceleration(A(x)     *
//                                                       *
//-------------------------------------------------------*

package com.osvaldo;

import java.util.*;
import org.matheclipse.core.eval.ExprEvaluator;
import org.matheclipse.core.interfaces.IExpr;

class osvaldo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExprEvaluator engine = new ExprEvaluator();

            System.out.println("Digite a funcao V(x) e em seguida A(x) sera calculado automaticamente!");
            System.out.print("V(x) = "); String v_x = scanner.nextLine();
            IExpr a_x = engine.eval("D(" + v_x + ", x)"); System.out.println("A(x) = " + a_x);
            
            System.out.println("Calculando a altura 'h' de cada retangulo, h = (b - a) / 100 => h = 0.296155");      // Bla-Bla-Bla Bullshit
            System.out.println("Sabemos tambem que => x0 = a, x1 = a + h, x2 = a + 2h, ..., x100 = b");              // Bla-Bla-Bla Bullshit
            
            double a = 0, b = 29.6155, aceleracao_v = 0, aceleracao_a = 0;
            double h = (b-a)/100;

            double[] x_i = new double[100];            
            double[] v_de_x = new double[101];
            double[] a_de_x = new double[101];

                try {
                    for (int i = 0; i < 100; i++) {
                        x_i[i] = a + i * h;

                        v_de_x[i] = engine.eval("(" + v_x + ") /. x -> " + x_i[i]).evalf() * h;
                        a_de_x[i] = engine.eval("(" + a_x + ") /. x -> " + x_i[i]).evalf() * h;

                        aceleracao_v += v_de_x[i];
                        aceleracao_a += a_de_x[i];
                    }

                    aceleracao_v = aceleracao_v / (b-a) ;
                    aceleracao_a = aceleracao_a / (b-a) ;
                    
                    System.out.println("\n");
                    System.out.println("===============================================================");
                    System.out.println("                         RESULTADOS                            ");
                    System.out.println("===============================================================");
                    System.out.printf("\n-> Aceleracao media aproximada para V(x) = %.8f%n", aceleracao_v);
                    System.out.printf("-> Aceleracao media aproximada para A(x) = %.8f%n%n%n", (aceleracao_a));

                }             
                catch(Exception e) {
                    System.out.println("Possivel erro:");
                    e.printStackTrace();
                }
            
        scanner.close();
    }
}


// Defina o intervalo: a (tempo inicial) e b (tempo final). Calcule h = (b − a) / 100.
// Monte a tabela dos pontos: os pontos de divisão são
// x₀ = a, x₁ = a + h, x₂ = a + 2h, ..., x₁₀₀ = b.
// Calcule v em cada ponto: substitua cada xᵢ na função v(x). Isso dá 101 valores: v(x₀), v(x₁), ..., v(x₁₀₀).
// Calcule a área de cada retangulo:
// Aᵢ = v(xᵢ) · h, para i de 0 até 99. (altura = v(xᵢ), largura = h).
// Some as 100 áreas: S = A₀ + A₁ + ... + A₉₉. Esse S é a integral aproximada de v, ou seja, o espaço percorrido.
// Divida pelo tempo total: velocidade média = S / (b − a).
// a = 0 e b = 29,6155
// v(x) = 0.0000000102181*x^10 - 0.0000015296903*x^9 + 0.0000988848711*x^8 - 0.0036158450683*x^7 + 0.0822941166486*x^6 - 1.2083063865856*x^5 + 11.4682720077034*x^4 - 68.4129754912452*x^3 + 239.2037275549418*x^2 - 419.0541320761196*x + 236.7980918217093
// a(x) = 0.0000001021805*x^9 - 0.0000137672126*x^8 + 0.0007910789688*x^7 - 0.0253109154778*x^6 + 0.4937646998916*x^5 - 6.0415319329279*x^4 + 45.8730880308137*x^3 - 205.2389264737355*x^2 + 478.4074551098836*x - 419.0541320761196
