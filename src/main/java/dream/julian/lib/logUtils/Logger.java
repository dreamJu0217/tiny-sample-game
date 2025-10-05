package dream.julian.lib.logUtils;

import dream.julian.lib.consoleUtils.ConsoleUtility;

public class Logger {
    public static void log(LogLevel l, String text){
        System.out.print("[ ");
        ConsoleUtility.colorizedPrint(l.level, l.col);
        System.out.print(" ] ");
        System.out.println(text);
    }
}
