package yt;

import com.tencent.mm.storage.p3;

/* loaded from: classes5.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final p3 f439253a;

    /* renamed from: b, reason: collision with root package name */
    public final int f439254b;

    public e(p3 conversation, int i16) {
        kotlin.jvm.internal.o.g(conversation, "conversation");
        this.f439253a = conversation;
        this.f439254b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f439253a, eVar.f439253a) && this.f439254b == eVar.f439254b;
    }

    public int hashCode() {
        return (this.f439253a.hashCode() * 31) + Integer.hashCode(this.f439254b);
    }

    public String toString() {
        return "ConversationInfo(conversation=" + this.f439253a + ", position=" + this.f439254b + ')';
    }
}
