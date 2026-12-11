export const DRIVINGLICENSE_VALUES = ['am', 'a1', 'a2', 'a', 'b1', 'b', 'be', 'c1', 'c', 'c1e', 'ce', 'd1', 'd1e', 'd', 'd', 'de'] as const
export type DrivingLicense = (typeof DRIVINGLICENSE_VALUES)[number]

export const DRIVINGLICENSE_OPTIONS: ReadonlyArray<{ value: DrivingLicense; label: string }> = [
    { value: 'am', label: 'AM' },
    { value: 'a1', label: 'A1' },
    { value: 'a2', label: 'A2' },
    { value: 'a', label: 'A' },
    { value: 'b1', label: 'B1' },
    { value: 'b', label: 'B' },
    { value: 'be', label: 'BE' },
    { value: 'c1', label: 'C1' },
    { value: 'c', label: 'C' },
    { value: 'c1e', label: 'C1E' },
    { value: 'c', label: 'C' },
    { value: 'ce', label: 'CE' },
    { value: 'd1', label: 'D1' },
    { value: 'd1e', label: 'D1E' },
    { value: 'd', label: 'D' },
    { value: 'de', label: 'DE' },
]
