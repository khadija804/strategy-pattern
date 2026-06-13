package ma.enset;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) throws Exception {
        Context context = new Context();
        context.setStrategy( new StrategyImp1());
        context.effectuerOperation();
        Scanner scanner = new Scanner(System.in);
        Map<String,Strategy> strategyMap=new HashMap<>();
        Strategy strategy;
        while (true){
            System.out.println("Quelle strategie");
            String str = scanner.nextLine();
            strategy = strategyMap.get(str);
            if(strategy == null){
                System.out.println("creation d'un nouvel objet");
                strategy = (Strategy) Class.forName("ma.enset.StrategyImp"+str).getConstructor().newInstance();
                strategyMap.put(str,strategy);
            }
            context.setStrategy(strategy);
            context.effectuerOperation();
        }
    }
}