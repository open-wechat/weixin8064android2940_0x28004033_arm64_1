package zp;

import ah0.v;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.feature.emoji.m0;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import pj0.u;
import yp.r;

/* loaded from: classes10.dex */
public abstract class f extends pj0.d implements Runnable {

    /* renamed from: f */
    public final IEmojiInfo f446530f;

    /* renamed from: g */
    public boolean f446531g;

    /* renamed from: h */
    public boolean f446532h;

    /* renamed from: i */
    public boolean f446533i;

    /* renamed from: m */
    public boolean f446534m;

    /* renamed from: n */
    public boolean f446535n;

    /* renamed from: o */
    public final List f446536o;

    public f(IEmojiInfo emojiInfo) {
        o.g(emojiInfo, "emojiInfo");
        this.f446530f = emojiInfo;
        this.f446536o = Collections.synchronizedList(new LinkedList());
    }

    @Override // pj0.d
    public void a() {
        this.f446533i = true;
        run();
    }

    @Override // pj0.d
    public String d() {
        return e();
    }

    public abstract String e();

    public void f(boolean z16) {
        this.f446534m = z16;
        this.f446535n = true;
        if (this.f446533i) {
            b(u.f327774f);
        } else {
            ((m0) ((w5) n0.c(w5.class))).da(e());
        }
        v.J(null, new e(this, z16));
    }

    public final void g(r request) {
        o.g(request, "request");
        List list = this.f446536o;
        list.remove(request);
        if (list.size() == 0) {
            e();
            if (this.f446532h) {
                return;
            }
            ((m0) ((w5) n0.c(w5.class))).da(e());
            f(false);
        }
    }
}
