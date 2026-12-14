.class Ld9/a;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:Ld9/d;


# direct methods
.method public constructor <init>(Ld9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld9/a;->a:Ld9/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/a;->a:Ld9/d;

    .line 2
    .line 3
    check-cast p1, Ld9/x;

    .line 4
    .line 5
    invoke-static {p0, p1}, Ld9/d;->B(Ld9/d;Ld9/x;)Ld9/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
