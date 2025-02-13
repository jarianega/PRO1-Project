package opg5;

import java.io.IOException;

public class FileUtilTest {
    public static void main(String[] args) throws IOException {
        FileUtil fileUtil = new FileUtil();

        System.out.println(fileUtil.max("L32-Filer og Exceptions/src/opg5/fil.txt"));
        System.out.println(fileUtil.min("L32-Filer og Exceptions/src/opg5/fil.txt"));
        System.out.println(fileUtil.gennemsnit("L32-Filer og Exceptions/src/opg5/fil.txt"));

        System.out.println(fileUtil.max("L32-Filer og Exceptions/src/opg5/fil2.txt"));
        System.out.println(fileUtil.min("L32-Filer og Exceptions/src/opg5/fil2.txt"));
        System.out.println(fileUtil.gennemsnit("L32-Filer og Exceptions/src/opg5/fil2.txt"));
    }
}
