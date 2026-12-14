.class public final LA9/w$c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA9/w$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lm9/r;

.field final synthetic b:Ljava/io/ByteArrayInputStream;

.field final synthetic c:LA9/w;


# direct methods
.method public constructor <init>(Lm9/r;Ljava/io/ByteArrayInputStream;LA9/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA9/w$c$a;->a:Lm9/r;

    .line 2
    .line 3
    iput-object p2, p0, LA9/w$c$a;->b:Ljava/io/ByteArrayInputStream;

    .line 4
    .line 5
    iput-object p3, p0, LA9/w$c$a;->c:LA9/w;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lm9/p;
    .locals 2

    .line 1
    iget-object v0, p0, LA9/w$c$a;->a:Lm9/r;

    .line 2
    .line 3
    iget-object v1, p0, LA9/w$c$a;->b:Ljava/io/ByteArrayInputStream;

    .line 4
    .line 5
    iget-object p0, p0, LA9/w$c$a;->c:LA9/w;

    .line 6
    .line 7
    invoke-virtual {p0}, LA9/w;->s()Ly9/p;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ly9/p;->c()Ly9/n;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ly9/n;->k()Lm9/g;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {v0, v1, p0}, Lm9/r;->b(Ljava/io/InputStream;Lm9/g;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lm9/p;

    .line 24
    .line 25
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LA9/w$c$a;->a()Lm9/p;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
