package z8;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes15.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final List f442703a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final List f442704b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final List f442705c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final SpannableStringBuilder f442706d = new SpannableStringBuilder();

    /* renamed from: e, reason: collision with root package name */
    public int f442707e;

    /* renamed from: f, reason: collision with root package name */
    public int f442708f;

    /* renamed from: g, reason: collision with root package name */
    public int f442709g;

    /* renamed from: h, reason: collision with root package name */
    public int f442710h;

    /* renamed from: i, reason: collision with root package name */
    public int f442711i;

    /* renamed from: j, reason: collision with root package name */
    public int f442712j;

    public b(int i16, int i17) {
        c(i16, i17);
    }

    public SpannableString a() {
        int i16;
        SpannableStringBuilder spannableStringBuilder = this.f442706d;
        int length = spannableStringBuilder.length();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            List list = this.f442703a;
            if (i18 >= ((ArrayList) list).size()) {
                break;
            }
            spannableStringBuilder.setSpan(((ArrayList) list).get(i18), 0, length, 33);
            i18++;
        }
        while (true) {
            List list2 = this.f442704b;
            if (i17 >= ((ArrayList) list2).size()) {
                break;
            }
            a aVar = (a) ((ArrayList) list2).get(i17);
            int size = ((ArrayList) list2).size();
            int i19 = aVar.f442702c;
            if (i17 < size - i19) {
                i16 = ((a) ((ArrayList) list2).get(i19 + i17)).f442701b;
            } else {
                i16 = length;
            }
            spannableStringBuilder.setSpan(aVar.f442700a, aVar.f442701b, i16, 33);
            i17++;
        }
        if (this.f442712j != -1) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f442712j, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public boolean b() {
        return ((ArrayList) this.f442703a).isEmpty() && ((ArrayList) this.f442704b).isEmpty() && this.f442705c.isEmpty() && this.f442706d.length() == 0;
    }

    public void c(int i16, int i17) {
        this.f442703a.clear();
        this.f442704b.clear();
        this.f442705c.clear();
        this.f442706d.clear();
        this.f442707e = 15;
        this.f442708f = 0;
        this.f442709g = 0;
        this.f442710h = i16;
        this.f442711i = i17;
        this.f442712j = -1;
    }

    public void d(CharacterStyle characterStyle, int i16) {
        ((ArrayList) this.f442704b).add(new a(characterStyle, this.f442706d.length(), i16));
    }

    public String toString() {
        return this.f442706d.toString();
    }
}
