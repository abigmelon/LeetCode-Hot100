package p12_stack;

/**
 * 字符串解码
 */
public class Solution394 {
    public String decodeString(String s) {
        if (s.isEmpty()) return s;

        if (Character.isLetter(s.charAt(0))) {
            return s.charAt(0) + decodeString(s.substring(1));
        }

        if (Character.isDigit(s.charAt(0))) {
            int i = s.indexOf('[');
            int delta = 1;
            for (int j = i + 1; ; j++) {
                if (s.charAt(j) == '[') {
                    delta++;
                } else if (s.charAt(j) == ']') {
                    delta--;
                }
                if (delta == 0) {
                    int k = Integer.parseInt(s.substring(0, i));
                    String str = decodeString(s.substring(i + 1, j));
                    return new StringBuilder().
                            repeat(str, k).
                            append(decodeString(s.substring(j + 1))).
                            toString();
                }
            }
        }

        return null;
    }
}

/*
递归的处理这个问题。
首先判断第一个字符。要么是字母，要么是数字。
如果是字母，就直接正常输出当前位置，然后递归处理substring(1)。
如果是数字，说明后面的某个地方肯定出现了'['和']'，而且它们一定是成对出现的。
先找到'['的下标，然后用一个变量记录左括号数和右括号数的差值，差值为0时就找到了']'的下标。
找到下标之后，现在有数字开始的地方的下标，有'['的下标，有']'的下标。
使用Integer提供的方法转换数字，然后中括号内的内容递归处理一次（因为可能会有嵌套）。
递归返回的结果在StringBuilder上重复数字次，然后递归处理最后的部分，最后toString。
 */
