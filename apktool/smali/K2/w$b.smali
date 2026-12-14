.class LK2/w$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LM1/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/w;->x(LK2/n$a;)LM1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LK2/n$a;

.field final synthetic b:LK2/w;


# direct methods
.method constructor <init>(LK2/w;LK2/n$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/w$b;->b:LK2/w;

    .line 2
    .line 3
    iput-object p2, p0, LK2/w$b;->a:LK2/n$a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, LK2/w$b;->b:LK2/w;

    .line 2
    .line 3
    iget-object p0, p0, LK2/w$b;->a:LK2/n$a;

    .line 4
    .line 5
    invoke-static {p1, p0}, LK2/w;->i(LK2/w;LK2/n$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
