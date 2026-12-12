package org.javacream.switch_and_yield;

public class Demo {
    public static void main(String[] args) {
        var d = new Demo();
    }

    public void demoSwitchJava8WithAction(Integer day){
        switch(day){
            case 1,2,3,4,5:
                System.out.println("workday");
                break;
            case 6,7:
                System.out.println("weekend");
                break;
        }
    }
    public String demoSwitchJava8WithReturn(Integer day){
        String result;
        switch(day){
            case 1,2,3,4,5:
                result = "workday";
                break;
            case 6,7:
                result = "weekend";
                break;
            default:
                result = "not a day";
        }
        return result;
    }

    public String demoSwitchWithYield(Integer day){
        String result = switch(day){
            case 1,2,3,4,5:
                yield "workday";
            case 6,7:
                yield "weekend";
            default:
                yield "not a day";
        };
        //...
        return result;
    }
    public String demoEnhancedSwitch(Integer day){
        return switch(day){
            case 1,2,3,4,5 -> {System.out.println("Hello"); yield "workday";}
            case 6,7 -> "weekend";
            default -> "not a day";
        };
    }

}