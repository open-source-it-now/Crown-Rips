.class LO8/S;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LO8/T;

.field private final b:LL8/d;


# direct methods
.method public constructor <init>(LO8/T;LL8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO8/S;->a:LO8/T;

    .line 5
    .line 6
    iput-object p2, p0, LO8/S;->b:LL8/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/S;->a:LO8/T;

    .line 2
    .line 3
    iget-object p0, p0, LO8/S;->b:LL8/d;

    .line 4
    .line 5
    invoke-static {v0, p0}, LO8/T;->i1(LO8/T;LL8/d;)LO8/T;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
