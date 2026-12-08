public class ParserDemo {

    public static void main(String[] args) {

        // TO COMPLETE
        // Change the path!
        String file = "prog1.jay";
        if (args.length > 0)
            file = args[0];

        TokenStream tStream = new TokenStream(file);
        ConcreteSyntax cSyntax = new ConcreteSyntax(tStream);
        Program p = cSyntax.program();
        System.out.println(p.display());
    }

}