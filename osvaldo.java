
// WARNING! This code was wrriten in portugues, reason, because i made it exclusively for my university!

//-------------------------------------------------------//
//  made by...: Henrico Avila                            *
//  date......: 12/01/2026                               *
//  proposal..: Find an approximation for the S(x) root  *
//              using the Newton-Raphson Method.         *
//-------------------------------------------------------*

import java.util.*;
import org.matheclipse.core.eval.ExprEvaluator;
import org.matheclipse.core.interfaces.IExpr;

class osvaldo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExprEvaluator engine = new ExprEvaluator();

            System.out.println("Digite a funcao S(x): ");
            System.out.print("S(x) = "); String s_x = scanner.nextLine();
            
            System.out.print("Ecolha a acelaracao N m/s: "); double N = scanner.nextDouble();

            boolean verificacao = true;

                try {
                    IExpr derivada_s_x = engine.eval("D(" + s_x + ", x)");  System.out.println("a(x) = " + derivada_s_x);

                    System.out.print("Escolha um chute > "); double chute = scanner.nextDouble();

                        for(int k = 0; k < 20; k++) {

                            IExpr resultado_fx = engine.eval( "(" + s_x + ") /. x -> " + chute);
                            IExpr resultado_dx = engine.eval("(" + derivada_s_x + ") /. x -> " + chute);
                            
                            double sx = resultado_fx.evalf() - N;
                            double ax = resultado_dx.evalf();

                            if(ax == 0) { 
                                verificacao = false;
                                break; 
                            }

                            double erro = sx / ax;
                            chute -= erro;

                            if (Math.abs(erro) <= 0.001) {
                                break;
                            }
                        }

                    if(verificacao == true) {
                        System.out.printf("%nRaiz aproximada = %.4f%n%n", chute);
                    }
                    if(verificacao == false) {
                        System.out.println("a(chute) = 0, tente outro chute!");
                    }

                } 
                catch(Exception e) {
                    System.out.println("Possivel erro:");
                    e.printStackTrace();
                }
                
            
        scanner.close();
    }
}


