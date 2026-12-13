export const VEHICLETYPE_VALUES = ['ktw', 'nktw', 'rtw', 'nef', 'itw', 'rth'] as const
export type VehicleType = (typeof VEHICLETYPE_VALUES)[number]

export const VEHICLETYPE_OPTIONS: ReadonlyArray<{ value: VehicleType; label: string }> = [
    { value: 'ktw', label: 'KTW' },
    { value: 'nktw', label: 'NKTW' },
    { value: 'rtw', label: 'RTW' },
    { value: 'nef', label: 'NEF' },
    { value: 'itw', label: 'ITW' },
    { value: 'rth', label: 'RTH' },
]
