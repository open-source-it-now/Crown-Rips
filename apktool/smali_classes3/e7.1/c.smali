.class public final synthetic Le7/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;


# instance fields
.field public final synthetic a:Ljava/lang/ref/WeakReference;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Le7/e;

.field public final synthetic d:LV6/d;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;Le7/e;LV6/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le7/c;->a:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    iput-object p2, p0, Le7/c;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Le7/c;->c:Le7/e;

    .line 9
    .line 10
    iput-object p4, p0, Le7/c;->d:LV6/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;Lexpo/modules/kotlin/jni/PromiseImpl;)V
    .locals 6

    .line 1
    iget-object v0, p0, Le7/c;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    iget-object v1, p0, Le7/c;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Le7/c;->c:Le7/e;

    .line 6
    .line 7
    iget-object v3, p0, Le7/c;->d:LV6/d;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Le7/e;->p(Ljava/lang/ref/WeakReference;Ljava/lang/String;Le7/e;LV6/d;[Ljava/lang/Object;Lexpo/modules/kotlin/jni/PromiseImpl;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
