.class public final Ld9/h$a$b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ld9/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld9/h$a$b;->d(Lk9/b;)Ld9/x$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final synthetic a:Ld9/x$a;

.field final synthetic b:Ld9/x$a;

.field final synthetic c:Ld9/h$a$b;

.field final synthetic d:Ljava/util/ArrayList;


# direct methods
.method constructor <init>(Ld9/x$a;Ld9/h$a$b;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/h$a$b$a;->b:Ld9/x$a;

    .line 2
    .line 3
    iput-object p2, p0, Ld9/h$a$b$a;->c:Ld9/h$a$b;

    .line 4
    .line 5
    iput-object p3, p0, Ld9/h$a$b$a;->d:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Ld9/h$a$b$a;->a:Ld9/x$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld9/h$a$b$a;->b:Ld9/x$a;

    .line 2
    .line 3
    invoke-interface {v0}, Ld9/x$a;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ld9/h$a$b$a;->c:Ld9/h$a$b;

    .line 7
    .line 8
    invoke-static {v0}, Ld9/h$a$b;->f(Ld9/h$a$b;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lq9/a;

    .line 13
    .line 14
    iget-object p0, p0, Ld9/h$a$b$a;->d:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->F0(Ljava/util/List;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, LM8/c;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lq9/a;-><init>(LM8/c;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public b(Lk9/f;Lk9/b;Lk9/f;)V
    .locals 1

    .line 1
    const-string v0, "enumClassId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enumEntryName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Ld9/h$a$b$a;->a:Ld9/x$a;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2, p3}, Ld9/x$a;->b(Lk9/f;Lk9/b;Lk9/f;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public c(Lk9/f;Lk9/b;)Ld9/x$a;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ld9/h$a$b$a;->a:Ld9/x$a;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2}, Ld9/x$a;->c(Lk9/f;Lk9/b;)Ld9/x$a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public d(Lk9/f;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/h$a$b$a;->a:Ld9/x$a;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Ld9/x$a;->d(Lk9/f;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Lk9/f;)Ld9/x$b;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/h$a$b$a;->a:Ld9/x$a;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ld9/x$a;->e(Lk9/f;)Ld9/x$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public f(Lk9/f;Lq9/f;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ld9/h$a$b$a;->a:Ld9/x$a;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2}, Ld9/x$a;->f(Lk9/f;Lq9/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
