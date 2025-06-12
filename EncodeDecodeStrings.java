import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeDecodeStrings {

  public static void main(String[] args) {
    List<String> strs = Arrays.asList("neet", "code", "love", "you");
    EncodeDecodeStrings encodeco = new EncodeDecodeStrings();
    String encode_result = encodeco.encode(strs);
    System.out.println(encode_result);
    List<String> decode_result = encodeco.decode(encode_result);
    System.out.println(decode_result);
  }

  public String encode(List<String> strs) {
    StringBuilder encoded = new StringBuilder();
    for (String s : strs) {
      encoded.append(s.length()).append('#').append(s);
    }
    return encoded.toString();
  }

  public List<String> decode(String str) {
    List<String> decoded = new ArrayList<>();
    int i = 0;
    while (i < str.length()) {
      int j = i;
      while (str.charAt(j) != '#') {
        j++;
      }
      int length = Integer.parseInt(str.substring(i, j));
      i = j + 1;
      j = i + length;
      decoded.add(str.substring(i, j));
      i = j;
    }
    return decoded;
  }
}
