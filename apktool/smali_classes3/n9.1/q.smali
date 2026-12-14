.class Ln9/q;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:Ln9/u;


# direct methods
.method public constructor <init>(Ln9/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln9/q;->a:Ln9/u;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Ln9/q;->a:Ln9/u;

    .line 2
    .line 3
    check-cast p1, LC9/B0;

    .line 4
    .line 5
    invoke-static {p0, p1}, Ln9/u;->i0(Ln9/u;LC9/B0;)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
