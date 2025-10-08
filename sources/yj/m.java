package yj;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f437149a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f437150b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final int f437151c;

    public m(String str, int i16) {
        if (str == null) {
            this.f437149a = "http://dldir1v6.qq.com/weixin/android/";
        } else {
            this.f437149a = str;
        }
        this.f437151c = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static yj.m a(java.lang.String r19) throws javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yj.m.a(java.lang.String):yj.m");
    }

    public String b() {
        StringBuilder sb6 = new StringBuilder();
        Map map = this.f437150b;
        sb6.append(String.format("<patchupdate base=\"%s\" count=\"%d\" versioncode=\"%d\">", this.f437149a, Integer.valueOf(((HashMap) map).size()), Integer.valueOf(this.f437151c)));
        Iterator it = ((HashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            l lVar = (l) ((Map.Entry) it.next()).getValue();
            sb6.append(String.format("<item old=\"%s\" new=\"%s\" patch=\"%s\" url=\"%s\" size=\"%s\"></item>", lVar.f437144a, lVar.f437145b, lVar.f437146c, lVar.f437147d, Integer.valueOf(lVar.f437148e)));
        }
        sb6.append("</patchupdate>");
        return sb6.toString();
    }
}
