package y92;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class e1 implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence source, int i16, int i17, Spanned dest, int i18, int i19) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(dest, "dest");
        int i26 = 0;
        int i27 = 0;
        while (true) {
            int i28 = 2;
            if (i26 >= dest.length()) {
                break;
            }
            String string = Character.toString(dest.charAt(i26));
            kotlin.jvm.internal.o.f(string, "toString(...)");
            Pattern patternCompile = Pattern.compile("[\u4e00-\u9fa5]");
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            if (!patternCompile.matcher(string).matches()) {
                i28 = 1;
            }
            i27 += i28;
            i26++;
        }
        while (i16 < i17) {
            String string2 = Character.toString(source.charAt(i16));
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            Pattern patternCompile2 = Pattern.compile("[\u4e00-\u9fa5]");
            kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
            i27 += patternCompile2.matcher(string2).matches() ? 2 : 1;
            if (i27 > 8) {
                return "";
            }
            i16++;
        }
        return source;
    }
}
