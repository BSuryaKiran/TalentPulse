import { Filter, RotateCcw, MapPin, Briefcase, Award, Layers } from 'lucide-react';

const JobFilter = ({
  filters,
  setFilters,
  resetFilters,
  domains = [],
  locations = [],
  employmentTypes = [],
  experienceLevels = [],
}) => {
  const handleDomainChange = (domain) => {
    setFilters((prev) => {
      const exists = prev.domains.includes(domain);
      const updated = exists
        ? prev.domains.filter((d) => d !== domain)
        : [...prev.domains, domain];
      return { ...prev, domains: updated };
    });
  };

  const handleLocationChange = (e) => {
    setFilters((prev) => ({ ...prev, location: e.target.value }));
  };

  const handleEmploymentTypeChange = (type) => {
    setFilters((prev) => {
      const exists = prev.employmentTypes.includes(type);
      const updated = exists
        ? prev.employmentTypes.filter((t) => t !== type)
        : [...prev.employmentTypes, type];
      return { ...prev, employmentTypes: updated };
    });
  };

  const handleExperienceLevelChange = (level) => {
    setFilters((prev) => {
      const exists = prev.experienceLevels.includes(level);
      const updated = exists
        ? prev.experienceLevels.filter((l) => l !== level)
        : [...prev.experienceLevels, level];
      return { ...prev, experienceLevels: updated };
    });
  };

  const hasActiveFilters =
    (filters.domains && filters.domains.length > 0) ||
    filters.location !== '' ||
    filters.employmentTypes.length > 0 ||
    filters.experienceLevels.length > 0;

  return (
    <div className="job-filter-sidebar">
      <div className="filter-header">
        <div className="filter-title">
          <Filter size={18} />
          <h3>Filter Jobs</h3>
        </div>
        {hasActiveFilters && (
          <button onClick={resetFilters} className="btn-reset-filters" title="Reset all filters">
            <RotateCcw size={14} />
            <span>Reset</span>
          </button>
        )}
      </div>

      {/* Domain / Role Category Filter */}
      {domains.length > 0 && (
        <div className="filter-group">
          <label className="filter-group-title">
            <Layers size={15} />
            <span>Domain / Role Category</span>
          </label>
          <div className="filter-checkbox-group">
            {domains.map((dom) => {
              const isSelected = filters.domains && filters.domains.includes(dom);
              return (
                <label
                  key={dom}
                  className={`filter-checkbox-label ${isSelected ? 'active' : ''}`}
                  style={{ fontSize: '0.8125rem' }}
                >
                  <input
                    type="checkbox"
                    checked={!!isSelected}
                    onChange={() => handleDomainChange(dom)}
                  />
                  <span>{dom}</span>
                </label>
              );
            })}
          </div>
        </div>
      )}

      {/* Location Filter */}
      <div className="filter-group">
        <label className="filter-group-title">
          <MapPin size={15} />
          <span>Location</span>
        </label>
        <select
          value={filters.location}
          onChange={handleLocationChange}
          className="filter-select"
        >
          <option value="">All Locations</option>
          {locations.map((loc) => (
            <option key={loc} value={loc}>
              {loc}
            </option>
          ))}
        </select>
      </div>

      {/* Employment Type Filter */}
      <div className="filter-group">
        <label className="filter-group-title">
          <Briefcase size={15} />
          <span>Employment Type</span>
        </label>
        <div className="filter-checkbox-group">
          {employmentTypes.map((type) => {
            const isChecked = filters.employmentTypes.includes(type);
            return (
              <label key={type} className={`filter-checkbox-label ${isChecked ? 'active' : ''}`}>
                <input
                  type="checkbox"
                  checked={isChecked}
                  onChange={() => handleEmploymentTypeChange(type)}
                />
                <span>{type}</span>
              </label>
            );
          })}
        </div>
      </div>

      {/* Experience Level Filter */}
      <div className="filter-group">
        <label className="filter-group-title">
          <Award size={15} />
          <span>Experience Level</span>
        </label>
        <div className="filter-checkbox-group">
          {experienceLevels.map((level) => {
            const isChecked = filters.experienceLevels.includes(level);
            return (
              <label key={level} className={`filter-checkbox-label ${isChecked ? 'active' : ''}`}>
                <input
                  type="checkbox"
                  checked={isChecked}
                  onChange={() => handleExperienceLevelChange(level)}
                />
                <span>{level}</span>
              </label>
            );
          })}
        </div>
      </div>
    </div>
  );
};

export default JobFilter;
