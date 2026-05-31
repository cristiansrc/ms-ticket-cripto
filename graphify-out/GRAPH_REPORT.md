# Graph Report - ms-ticket-cripto  (2026-05-31)

## Corpus Check
- 58 files · ~16,376 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 321 nodes · 343 edges · 45 communities (27 shown, 18 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 2 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `9215a44c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- [[_COMMUNITY_Community 0|Community 0]]
- [[_COMMUNITY_Community 1|Community 1]]
- [[_COMMUNITY_Community 2|Community 2]]
- [[_COMMUNITY_Community 3|Community 3]]
- [[_COMMUNITY_Community 4|Community 4]]
- [[_COMMUNITY_Community 5|Community 5]]
- [[_COMMUNITY_Community 6|Community 6]]
- [[_COMMUNITY_Community 7|Community 7]]
- [[_COMMUNITY_Community 8|Community 8]]
- [[_COMMUNITY_Community 9|Community 9]]
- [[_COMMUNITY_Community 10|Community 10]]
- [[_COMMUNITY_Community 11|Community 11]]
- [[_COMMUNITY_Community 12|Community 12]]
- [[_COMMUNITY_Community 13|Community 13]]
- [[_COMMUNITY_Community 14|Community 14]]
- [[_COMMUNITY_Community 15|Community 15]]
- [[_COMMUNITY_Community 16|Community 16]]
- [[_COMMUNITY_Community 17|Community 17]]
- [[_COMMUNITY_Community 18|Community 18]]
- [[_COMMUNITY_Community 19|Community 19]]
- [[_COMMUNITY_Community 20|Community 20]]
- [[_COMMUNITY_Community 21|Community 21]]
- [[_COMMUNITY_Community 22|Community 22]]
- [[_COMMUNITY_Community 23|Community 23]]
- [[_COMMUNITY_Community 24|Community 24]]
- [[_COMMUNITY_Community 25|Community 25]]
- [[_COMMUNITY_Community 26|Community 26]]
- [[_COMMUNITY_Community 27|Community 27]]
- [[_COMMUNITY_Community 28|Community 28]]
- [[_COMMUNITY_Community 29|Community 29]]
- [[_COMMUNITY_Community 30|Community 30]]
- [[_COMMUNITY_Community 31|Community 31]]
- [[_COMMUNITY_Community 32|Community 32]]
- [[_COMMUNITY_Community 33|Community 33]]
- [[_COMMUNITY_Community 34|Community 34]]
- [[_COMMUNITY_Community 35|Community 35]]
- [[_COMMUNITY_Community 36|Community 36]]
- [[_COMMUNITY_Community 37|Community 37]]
- [[_COMMUNITY_Community 38|Community 38]]
- [[_COMMUNITY_Community 39|Community 39]]
- [[_COMMUNITY_Community 40|Community 40]]
- [[_COMMUNITY_Community 41|Community 41]]
- [[_COMMUNITY_Community 42|Community 42]]

## God Nodes (most connected - your core abstractions)
1. `What You Must Do When Invoked` - 16 edges
2. `/graphify` - 15 edges
3. `GlobalExceptionHandler` - 9 edges
4. `ResponseEntity` - 8 edges
5. `ErrorResponse` - 8 edges
6. `deploy()` - 8 edges
7. `JsonToMapConverter` - 7 edges
8. `MintService` - 6 edges
9. `PolygonMintAdapter` - 6 edges
10. `WalletRepository` - 6 edges

## Surprising Connections (you probably didn't know these)
- `PolygonMintAdapter` --implements--> `PolygonMintAdapterPort`  [EXTRACTED]
  src/main/kotlin/com/ms/ticket/cripto/infrastructure/adapter/output/blockchain/PolygonMintAdapter.kt → src/main/kotlin/com/ms/ticket/cripto/application/port/output/PolygonMintAdapterPort.kt
- `toEntity()` --calls--> `IllegalArgumentException`  [INFERRED]
  src/main/kotlin/com/ms/ticket/cripto/infrastructure/adapter/output/db/jpa/mapper/MintPersistenceMapper.kt → src/main/kotlin/com/ms/ticket/cripto/infrastructure/adapter/input/rest/error/GlobalExceptionHandler.kt
- `ContractService` --implements--> `IContractService`  [EXTRACTED]
  src/main/kotlin/com/ms/ticket/cripto/application/service/ContractService.kt → src/main/kotlin/com/ms/ticket/cripto/application/port/input/IContractService.kt
- `MintService` --implements--> `IMintService`  [EXTRACTED]
  src/main/kotlin/com/ms/ticket/cripto/application/service/MintService.kt → src/main/kotlin/com/ms/ticket/cripto/application/port/input/IMintService.kt
- `WalletService` --implements--> `IWalletService`  [EXTRACTED]
  src/main/kotlin/com/ms/ticket/cripto/application/service/WalletService.kt → src/main/kotlin/com/ms/ticket/cripto/application/port/input/IWalletService.kt

## Import Cycles
- None detected.

## Communities (45 total, 18 thin omitted)

### Community 0 - "Community 0"
Cohesion: 0.14
Nodes (16): DuplicateResourceException, EntityNotFoundException, GlobalExceptionHandler, ErrorResponse, Exception, HttpStatus, IllegalArgumentException, InvalidBusinessRuleException (+8 more)

### Community 1 - "Community 1"
Cohesion: 0.09
Nodes (17): JpaRepository, IContractRepository, IMintRepository, MintRepository, WalletRepository, ContractEntity, Long, UUID (+9 more)

### Community 2 - "Community 2"
Cohesion: 0.11
Nodes (19): Part A - Structural extraction for code files, Part B - Semantic extraction (parallel subagents), Part C - Merge AST + semantic into final extraction, Step 0 - Clone GitHub repo(s) (only if a GitHub URL was given), Step 1 - Ensure graphify is installed, Step 2.5 - Transcribe video / audio files (only if video files detected), Step 2 - Detect files, Step 3 - Extract entities and relationships (+11 more)

### Community 3 - "Community 3"
Cohesion: 0.14
Nodes (10): IMintService, MintService, Mint, UUID, Any, Contract, Map, Mint (+2 more)

### Community 4 - "Community 4"
Cohesion: 0.18
Nodes (15): BigInteger, Contract, ContractGasProvider, deploy(), EventContract, getTransferEvents(), load(), TransferEventResponse (+7 more)

### Community 5 - "Community 5"
Cohesion: 0.12
Nodes (16): For --cluster-only, For git commit hook, For /graphify add, For /graphify explain, For /graphify path, For /graphify query, For native CLAUDE.md integration, For --update (incremental re-extraction) (+8 more)

### Community 6 - "Community 6"
Cohesion: 0.13
Nodes (11): PolygonContractAdapter, DeploymentResult, DeploymentStatus, DeploymentResult, DeploymentStatus, PolygonContractAdapterPort, Contract, String (+3 more)

### Community 7 - "Community 7"
Cohesion: 0.23
Nodes (8): PolygonMintAdapter, MintBlockchainStatus, MintSubmissionResult, Any, Map, String, TransactionReceipt, Web3j

### Community 8 - "Community 8"
Cohesion: 0.20
Nodes (6): IContractService, ContractService, Contract, UUID, Contract, UUID

### Community 9 - "Community 9"
Cohesion: 0.20
Nodes (9): API Endpoints, Arquitectura, Características Principales, Construcción, Cómo Empezar, Ejecución, Microservicio de Cripto - Portal de Boletas, Prerrequisitos (+1 more)

### Community 10 - "Community 10"
Cohesion: 0.20
Nodes (6): PolygonWalletAdapter, PolygonWalletAdapterPort, GeneratedWallet, String, GeneratedWallet, String

### Community 11 - "Community 11"
Cohesion: 0.28
Nodes (6): MintRequest, MintController, MintResponse, ResponseEntity, UUID, TicketsApi

### Community 12 - "Community 12"
Cohesion: 0.28
Nodes (6): ContractsApi, JobStatusRequest, ContractController, JobStatusResponse, ResponseEntity, UUID

### Community 13 - "Community 13"
Cohesion: 0.31
Nodes (6): MintBlockchainStatus, MintSubmissionResult, PolygonMintAdapterPort, Any, Map, String

### Community 14 - "Community 14"
Cohesion: 0.46
Nodes (5): AttributeConverter, JsonToMapConverter, Any, Map, String

### Community 15 - "Community 15"
Cohesion: 0.25
Nodes (4): IWalletService, WalletService, Wallet, Wallet

### Community 16 - "Community 16"
Cohesion: 0.36
Nodes (6): BusinessException, DuplicateResourceException, EntityNotFoundException, InvalidBusinessRuleException, ResourceNotFoundException, RuntimeException

### Community 17 - "Community 17"
Cohesion: 0.29
Nodes (5): WalletController, ResponseEntity, WalletGenerateResponse, WalletGenerateRequest, WalletsApi

### Community 18 - "Community 18"
Cohesion: 0.40
Nodes (4): Array, Application, main(), String

### Community 19 - "Community 19"
Cohesion: 0.40
Nodes (4): toDomain(), toEntity(), Contract, ContractEntity

### Community 20 - "Community 20"
Cohesion: 0.40
Nodes (4): toDomain(), toJobStatusResponse(), Contract, JobStatusResponse

### Community 21 - "Community 21"
Cohesion: 0.40
Nodes (4): toDomain(), toResponse(), Mint, MintResponse

### Community 22 - "Community 22"
Cohesion: 0.40
Nodes (4): toDomain(), toEntity(), Wallet, WalletEntity

### Community 23 - "Community 23"
Cohesion: 0.40
Nodes (4): toDomain(), toResponse(), Wallet, WalletGenerateResponse

### Community 24 - "Community 24"
Cohesion: 0.40
Nodes (3): SecurityConfig, HttpSecurity, SecurityFilterChain

## Knowledge Gaps
- **128 isolated node(s):** `@openzeppelin/contracts`, `Application`, `Array`, `String`, `UUID` (+123 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **18 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `IllegalArgumentException` connect `Community 0` to `Community 3`?**
  _High betweenness centrality (0.011) - this node is a cross-community bridge._
- **Why does `What You Must Do When Invoked` connect `Community 2` to `Community 5`?**
  _High betweenness centrality (0.009) - this node is a cross-community bridge._
- **Why does `/graphify` connect `Community 5` to `Community 2`?**
  _High betweenness centrality (0.008) - this node is a cross-community bridge._
- **What connects `@openzeppelin/contracts`, `Application`, `Array` to the rest of the system?**
  _128 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.14461538461538462 - nodes in this community are weakly interconnected._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.09333333333333334 - nodes in this community are weakly interconnected._
- **Should `Community 2` be split into smaller, more focused modules?**
  _Cohesion score 0.10526315789473684 - nodes in this community are weakly interconnected._