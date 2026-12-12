package org.javacream.training.java11.processhandle_und_stackwalker;

/** Minimales Beispiel: ProcessHandle und StackWalker. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(ProcessHandle.current().pid());
        String method = StackWalker.getInstance().walk(frames -> frames.findFirst().map(StackWalker.StackFrame::getMethodName).orElse("?"));
        System.out.println(method);
    }
}
