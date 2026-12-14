.class public final synthetic LV6/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:LV6/d;

.field public final synthetic b:Ljava/lang/ref/WeakReference;


# direct methods
.method public synthetic constructor <init>(LV6/d;Ljava/lang/ref/WeakReference;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV6/a;->a:LV6/d;

    .line 5
    .line 6
    iput-object p2, p0, LV6/a;->b:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LV6/a;->a:LV6/d;

    .line 2
    .line 3
    iget-object p0, p0, LV6/a;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-static {v0, p0}, LV6/d;->b(LV6/d;Ljava/lang/ref/WeakReference;)Lm7/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
