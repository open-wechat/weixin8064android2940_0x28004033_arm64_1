package yf3;

import java.util.LinkedList;
import xp4.a;

/* loaded from: classes7.dex */
public class i9 implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f435639a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f435640b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedList f435641c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j9 f435642d;

    public i9(j9 j9Var, a aVar, String str, LinkedList linkedList) {
        this.f435642d = j9Var;
        this.f435639a = aVar;
        this.f435640b = str;
        this.f435641c = linkedList;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        String str2;
        com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
        j9 j9Var = this.f435642d;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) h7VarR).n(j9Var.f435664f.K.h1(), true);
        String str3 = "";
        if (d3VarN != null && (str2 = d3VarN.f248426y1) != null) {
            str3 = str2;
        }
        a aVar = this.f435639a;
        aVar.m(str3);
        aVar.a(j9Var.f435664f.K.h1(), this.f435640b, this.f435641c);
    }
}
