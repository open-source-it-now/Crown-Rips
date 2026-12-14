.class public final Ld9/e$e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ld9/x$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld9/e;->k(Ly9/N$a;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Ld9/e;

.field final synthetic b:Ljava/util/ArrayList;


# direct methods
.method constructor <init>(Ld9/e;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/e$e;->a:Ld9/e;

    .line 2
    .line 3
    iput-object p2, p0, Ld9/e$e;->b:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(Lk9/b;LL8/h0;)Ld9/x$a;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ld9/e$e;->a:Ld9/e;

    .line 12
    .line 13
    iget-object p0, p0, Ld9/e$e;->b:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2, p0}, Ld9/e;->y(Lk9/b;LL8/h0;Ljava/util/List;)Ld9/x$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
