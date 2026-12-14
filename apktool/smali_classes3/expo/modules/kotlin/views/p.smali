.class public final Lexpo/modules/kotlin/views/p;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ljava/lang/ref/WeakReference;

.field private final b:Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;

.field private c:Lkotlin/jvm/functions/Function1;

.field private d:Z

.field private final e:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lexpo/modules/kotlin/views/i;)V
    .locals 1

    .line 1
    const-string v0, "expoView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lexpo/modules/kotlin/views/p;->a:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    new-instance p1, Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;

    .line 17
    .line 18
    invoke-direct {p1}, Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lexpo/modules/kotlin/views/p;->b:Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;

    .line 22
    .line 23
    new-instance p1, Lexpo/modules/kotlin/views/o;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lexpo/modules/kotlin/views/o;-><init>(Lexpo/modules/kotlin/views/p;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lexpo/modules/kotlin/views/p;->e:Ljava/lang/Runnable;

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic a(Lexpo/modules/kotlin/views/p;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/kotlin/views/p;->c(Lexpo/modules/kotlin/views/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lexpo/modules/kotlin/views/p;->c:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lexpo/modules/kotlin/views/p;->c:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iget-object p0, p0, Lexpo/modules/kotlin/views/p;->a:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lexpo/modules/kotlin/views/i;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lexpo/modules/kotlin/views/i;->getStateWrapper()Lcom/facebook/react/uimanager/W;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-interface {v0, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method private static final c(Lexpo/modules/kotlin/views/p;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lexpo/modules/kotlin/views/p;->d:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lexpo/modules/kotlin/views/p;->b()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
