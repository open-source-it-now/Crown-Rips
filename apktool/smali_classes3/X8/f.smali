.class LX8/f;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LX8/g;


# direct methods
.method public constructor <init>(LX8/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/f;->a:LX8/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/f;->a:LX8/g;

    .line 2
    .line 3
    check-cast p1, Lb9/a;

    .line 4
    .line 5
    invoke-static {p0, p1}, LX8/g;->a(LX8/g;Lb9/a;)LM8/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
