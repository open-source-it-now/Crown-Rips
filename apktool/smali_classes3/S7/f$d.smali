.class public final LS7/f$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU7/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS7/f;->k()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LS7/f;


# direct methods
.method constructor <init>(LS7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS7/f$d;->a:LS7/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LS7/f;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LS7/f$d;->c(LS7/f;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LS7/f;)V
    .locals 0

    .line 1
    invoke-static {p0}, LS7/f$d;->d(LS7/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(LS7/f;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    invoke-static {p0}, LS7/f;->b(LS7/f;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, LS7/f;->c(LS7/f;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object v0, LS7/f$b;->b:LS7/f$b;

    .line 13
    .line 14
    sget-object v1, LS7/f$b;->c:LS7/f$b;

    .line 15
    .line 16
    filled-new-array {v0, v1}, [LS7/f$b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lkotlin/collections/V;->j([Ljava/lang/Object;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, LS7/f;->d(LS7/f;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private static final d(LS7/f;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, LS7/f;->e(LS7/f;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS7/f$d;->a:LS7/f;

    .line 7
    .line 8
    new-instance v0, LS7/h;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, LS7/h;-><init>(LS7/f;Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onSuccess()V
    .locals 1

    .line 1
    iget-object p0, p0, LS7/f$d;->a:LS7/f;

    .line 2
    .line 3
    new-instance v0, LS7/g;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LS7/g;-><init>(LS7/f;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
