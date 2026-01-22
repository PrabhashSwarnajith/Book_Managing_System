## 2026-01-22 - JPA Constructor Projection and Read-Only Transactions
**Learning:** Using JPA Constructor Projections significantly reduces the footprint of read operations by avoiding the creation of heavy entity objects and skipping the persistence context's dirty checking mechanism. Combined with `@Transactional(readOnly = true)`, it provides a measurable boost in throughput and lower memory usage for read-heavy APIs.
**Action:** Always consider using Constructor Projections in the Repository layer for fetching data intended for DTOs, and mark read-only service methods as such.
