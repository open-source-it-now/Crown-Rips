.class LO8/e;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LO8/g;


# direct methods
.method public constructor <init>(LO8/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO8/e;->a:LO8/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/e;->a:LO8/g;

    .line 2
    .line 3
    check-cast p1, LC9/M0;

    .line 4
    .line 5
    invoke-static {p0, p1}, LO8/g;->I0(LO8/g;LC9/M0;)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
