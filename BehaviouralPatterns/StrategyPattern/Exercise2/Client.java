package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise2;

public class Client {
    public static void main(String[] args) {
        FormatStrategy plaintext=new PlainText();
        FormatStrategy htmlFormat=new HtmlFormat();
        FormatStrategy markdown = new Markdown();
        String document="Hello World!";
        FormatService formatService=new FormatService();
        formatService.setFormatStrategy(plaintext);
        System.out.println(formatService.format(document));
        formatService.setFormatStrategy(htmlFormat);
        System.out.println(formatService.format(document));
        formatService.setFormatStrategy(markdown);
        System.out.println(formatService.format(document));
    }
}
