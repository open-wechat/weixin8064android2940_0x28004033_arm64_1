package yl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface i {
    static /* synthetic */ Object a(i iVar, int i16, boolean z16, boolean z17, Continuation continuation, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            z17 = false;
        }
        return iVar.b(i16, z16, z17, continuation);
    }

    Object b(int i16, boolean z16, boolean z17, Continuation continuation);
}
