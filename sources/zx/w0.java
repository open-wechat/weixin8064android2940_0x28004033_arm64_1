package zx;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.p5;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f447870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(LinkedList linkedList) {
        super(1);
        this.f447870d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        p5 p5Var = new p5();
        if (it.has("key")) {
            p5Var.f243259d = it.get("key").toString();
            boolean[] zArr = p5Var.f243262g;
            zArr[1] = true;
            int i16 = 0;
            if (it.has("bypass")) {
                Object obj2 = it.get("bypass");
                if (obj2 instanceof String) {
                    if (((CharSequence) obj2).length() > 0) {
                        byte[] bytes = ((String) obj2).getBytes(wk5.c.f393260a);
                        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                        p5Var.f243260e = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
                        zArr[2] = true;
                    }
                } else if (obj2 instanceof JSONObject) {
                    byte[] bytes2 = obj2.toString().getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                    p5Var.f243260e = new com.tencent.mm.protobuf.g(bytes2, 0, bytes2.length);
                    zArr[2] = true;
                }
            }
            try {
                if (it.has(oa.b.LEVEL)) {
                    i16 = it.getInt(oa.b.LEVEL);
                }
            } catch (Exception e16) {
                m2.m("safeGetInt", "", e16);
            }
            p5Var.f243261f = i16;
            zArr[3] = true;
            this.f447870d.add(p5Var);
        }
        return oh5.f0.f319900a;
    }
}
